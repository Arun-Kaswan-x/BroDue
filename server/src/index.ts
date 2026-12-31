// BroDue sync Worker: verifies Firebase ID tokens, owns all money math,
// and serves delta sync over D1. See /server/migrations for the schema.

interface Env {
  DB: D1Database;
  FIREBASE_PROJECT_ID?: string;
  ADMIN_TOKEN?: string;
  // Service-account JSON (string) used to send FCM push messages.
  FIREBASE_SERVICE_ACCOUNT?: string;
  // Base64-encoded 32-byte AES-GCM key for invite-code storage at rest.
  INVITE_CODE_ENCRYPTION_KEY?: string;
  // Local development only: point at the Firebase Auth emulator's JWKS.
  // Unset in production, where Google's securetoken keys are always used.
  FIREBASE_JWKS_URL?: string;
}

type Row = Record<string, any>;

interface AuthUser {
  uid: string;
  email: string | null;
  name: string | null;
  picture: string | null;
}

const json = (data: unknown, status = 200) =>
  new Response(JSON.stringify(data), {
    status,
    headers: { "content-type": "application/json; charset=utf-8" },
  });

const nowMs = () => Date.now();

// ---------------------------------------------------------------------------
// Firebase ID-token verification (RS256 against Google's securetoken JWKS)
// ---------------------------------------------------------------------------

let jwksCache: { keys: any[]; at: number } | null = null;

function b64urlBytes(s: string): Uint8Array {
  const b64 = s.replace(/-/g, "+").replace(/_/g, "/");
  const padded = b64 + "=".repeat((4 - (b64.length % 4)) % 4);
  const bin = atob(padded);
  return Uint8Array.from(bin, (c) => c.charCodeAt(0));
}

const GOOGLE_JWKS_URL =
  "https://www.googleapis.com/service_accounts/v1/jwk/securetoken@system.gserviceaccount.com";

async function getJwk(kid: string, jwksUrl: string): Promise<any | null> {
  const fresh = jwksCache !== null && nowMs() - jwksCache.at < 3_600_000;
  if (fresh) {
    const hit = jwksCache!.keys.find((k) => k.kid === kid);
    if (hit) return hit;
  }
  const res = await fetch(jwksUrl);
  if (!res.ok) return null;
  const data: any = await res.json();
  jwksCache = { keys: data.keys ?? [], at: nowMs() };
  return jwksCache.keys.find((k) => k.kid === kid) ?? null;
}

async function verifyFirebaseToken(token: string, project: string, jwksUrl: string): Promise<AuthUser | null> {
  try {
    const parts = token.split(".");
    if (parts.length < 2 || parts.length > 3) return null;
    const dec = new TextDecoder();
    const header = JSON.parse(dec.decode(b64urlBytes(parts[0])));
    // Firebase Auth emulator (local dev only, selected by FIREBASE_JWKS_URL
    // being set in .dev.vars) issues unsigned alg=none tokens. Production
    // never sets that variable, so Google signatures are always required there.
    const isEmulator = jwksUrl !== GOOGLE_JWKS_URL;
    if (isEmulator && header.alg === "none") {
      const claims = JSON.parse(dec.decode(b64urlBytes(parts[1])));
      const nowSec = Math.floor(nowMs() / 1000);
      if (claims.iss !== `https://securetoken.google.com/${project}`) return null;
      if (claims.aud !== project) return null;
      if (typeof claims.exp !== "number" || claims.exp <= nowSec) return null;
      if (typeof claims.sub !== "string" || claims.sub.length === 0) return null;
      return {
        uid: claims.sub,
        email: typeof claims.email === "string" ? claims.email : null,
        name: typeof claims.name === "string" ? claims.name : null,
        picture: typeof claims.picture === "string" ? claims.picture : null,
      };
    }
    if (parts.length !== 3 || header.alg !== "RS256" || typeof header.kid !== "string") return null;
    const jwk = await getJwk(header.kid, jwksUrl);
    if (!jwk) return null;
    const key = await crypto.subtle.importKey(
      "jwk",
      jwk,
      { name: "RSASSA-PKCS1-v1_5", hash: "SHA-256" },
      false,
      ["verify"],
    );
    const ok = await crypto.subtle.verify(
      "RSASSA-PKCS1-v1_5",
      key,
      b64urlBytes(parts[2]) as BufferSource,
      new TextEncoder().encode(`${parts[0]}.${parts[1]}`),
    );
    if (!ok) return null;
    const claims = JSON.parse(dec.decode(b64urlBytes(parts[1])));
    const nowSec = Math.floor(nowMs() / 1000);
    if (claims.iss !== `https://securetoken.google.com/${project}`) return null;
    if (claims.aud !== project) return null;
    if (typeof claims.exp !== "number" || claims.exp <= nowSec) return null;
    if (typeof claims.sub !== "string" || claims.sub.length === 0) return null;
    return {
      uid: claims.sub,
      email: typeof claims.email === "string" ? claims.email : null,
      name: typeof claims.name === "string" ? claims.name : null,
      picture: typeof claims.picture === "string" ? claims.picture : null,
    };
  } catch {
    return null;
  }
}

async function requireAuth(req: Request, env: Env): Promise<AuthUser | null> {
  const header = req.headers.get("authorization") ?? "";
  const match = /^Bearer\s+(.+)$/i.exec(header.trim());
  if (!match) return null;
  const project = env.FIREBASE_PROJECT_ID || "akk-brodue";
  return verifyFirebaseToken(match[1].trim(), project, env.FIREBASE_JWKS_URL || GOOGLE_JWKS_URL);
}

// ---------------------------------------------------------------------------
// Small DB helpers
// ---------------------------------------------------------------------------

const stmt = (db: D1Database, sql: string, ...params: any[]) => db.prepare(sql).bind(...params);

async function firstRow(db: D1Database, sql: string, ...params: any[]): Promise<Row | null> {
  return (await stmt(db, sql, ...params).first()) as Row | null;
}

async function allRows(db: D1Database, sql: string, ...params: any[]): Promise<Row[]> {
  return ((await stmt(db, sql, ...params).all()) as any).results as Row[];
}

/** Upsert the user from verified token claims; writes only when a field changed. */
async function upsertUser(db: D1Database, user: AuthUser): Promise<void> {
  const now = nowMs();
  await stmt(
    db,
    `INSERT INTO users (uid, name, email, photo_url, created_at, updated_at)
     VALUES (?, ?, ?, ?, ?, ?)
     ON CONFLICT(uid) DO UPDATE SET
       name = COALESCE(excluded.name, users.name),
       email = COALESCE(excluded.email, users.email),
       photo_url = COALESCE(excluded.photo_url, users.photo_url),
       updated_at = excluded.updated_at
     WHERE (excluded.name IS NOT NULL AND users.name IS NOT excluded.name)
        OR (excluded.email IS NOT NULL AND users.email IS NOT excluded.email)
        OR (excluded.photo_url IS NOT NULL AND users.photo_url IS NOT excluded.photo_url)`,
    user.uid,
    user.name,
    user.email,
    user.picture,
    now,
    now,
  ).run();
}

interface Quota {
  count: number;
  limit: number;
  over: boolean;
}

async function getQuota(db: D1Database, uid: string): Promise<Quota> {
  const row = await firstRow(
    db,
    `SELECT u.synced_person_count AS cnt,
            COALESCE(u.person_limit_override, c.default_person_limit) AS lim
     FROM users u CROSS JOIN config c
     WHERE u.uid = ? AND c.id = 1`,
    uid,
  );
  if (!row) return { count: 0, limit: 25, over: false };
  const count = Number(row.cnt);
  const limit = Number(row.lim);
  return { count, limit, over: count > limit };
}

const quotaError = (q: Quota) =>
  json({ error: "quota_exceeded", syncedPersonCount: q.count, effectiveLimit: q.limit }, 403);

/** Returns a 403 response when the account is over its synced-person limit. */
async function quotaGate(db: D1Database, uid: string): Promise<Response | null> {
  const q = await getQuota(db, uid);
  return q.over ? quotaError(q) : null;
}

async function getMembership(db: D1Database, personId: string, uid: string): Promise<Row | null> {
  return firstRow(db, `SELECT * FROM members WHERE person_id = ? AND uid = ?`, personId, uid);
}

const serializePerson = (r: Row) => ({
  id: r.id,
  name: r.name,
  mobile: r.mobile,
  currency: r.currency,
  // Archive is a local-only feature: never synced to/from the database.
  archived: false,
  sharedAsMe: r.shared_as_me === 1,
  ownerName: r.owner_name ?? null,
  ownerPhotoUrl: r.owner_photo_url ?? null,
  balanceMinor: Number(r.recv_total_minor) - Number(r.sent_total_minor),
  recvTotalMinor: Number(r.recv_total_minor),
  sentTotalMinor: Number(r.sent_total_minor),
  recvCount: Number(r.recv_count),
  sentCount: Number(r.sent_count),
  version: Number(r.version),
  deletedAt: r.deleted_at ?? null,
  updatedAt: Number(r.updated_at),
});

const serializeEntry = (r: Row) => ({
  id: r.id,
  type: r.type === 1 ? "Receive" : "Send",
  amountMinor: Number(r.amount_minor),
  note: r.note,
  timefilled: Number(r.timefilled),
  timereal: Number(r.timereal),
  category: r.category,
  categoryIcon: r.category_icon,
  createdBy: r.created_by,
  updatedBy: r.updated_by,
  createdByName: r.author_name ?? null,
  createdByPhotoUrl: r.author_photo_url ?? null,
  updatedByName: r.editor_name ?? null,
  updatedByPhotoUrl: r.editor_photo_url ?? null,
  version: Number(r.version),
  deletedAt: r.deleted_at ?? null,
});

const serializeMembership = (r: Row) => ({
  uid: r.uid,
  role: r.role,
  canCreate: r.can_create === 1,
  editScope: Number(r.edit_scope),
  canManageMembers: r.can_manage_members === 1,
  muted: r.muted === 1,
  joinedAt: Number(r.joined_at),
});

// ---------------------------------------------------------------------------
// Invite codes: 6 chars, letters + digits (unambiguous set), hash-only storage
// ---------------------------------------------------------------------------

const CODE_CHARS = "ABCDEFGHJKMNPQRSTUVWXYZ23456789"; // no 0/O/1/I/L confusion
const normalizeCode = (raw: string) => raw.toUpperCase().replace(/[^A-Z0-9]/g, "");

async function sha256Hex(text: string): Promise<string> {
  const digest = await crypto.subtle.digest("SHA-256", new TextEncoder().encode(text));
  return [...new Uint8Array(digest)].map((b) => b.toString(16).padStart(2, "0")).join("");
}

function newInviteCode(): string {
  const buf = new Uint32Array(6);
  crypto.getRandomValues(buf);
  return [...buf].map((n) => CODE_CHARS[n % CODE_CHARS.length]).join("");
}

let inviteKeyCache: { raw: string; key: CryptoKey } | null = null;

async function inviteKey(env: Env): Promise<CryptoKey | null> {
  const raw = env.INVITE_CODE_ENCRYPTION_KEY;
  if (!raw) return null;
  if (inviteKeyCache?.raw === raw) return inviteKeyCache.key;
  try {
    const bytes = Uint8Array.from(atob(raw), (c) => c.charCodeAt(0));
    if (bytes.length !== 32) return null;
    const key = await crypto.subtle.importKey("raw", bytes as BufferSource, { name: "AES-GCM" }, false, ["encrypt", "decrypt"]);
    inviteKeyCache = { raw, key };
    return key;
  } catch {
    return null;
  }
}

const toB64 = (bytes: Uint8Array) => btoa(String.fromCharCode(...bytes));
const fromB64 = (s: string) => Uint8Array.from(atob(s), (c) => c.charCodeAt(0));

async function encryptInviteCode(env: Env, code: string): Promise<string | null> {
  const key = await inviteKey(env);
  if (!key) return null;
  const iv = crypto.getRandomValues(new Uint8Array(12));
  const ct = await crypto.subtle.encrypt({ name: "AES-GCM", iv: iv as BufferSource }, key, new TextEncoder().encode(code));
  return `v1.${toB64(iv)}.${toB64(new Uint8Array(ct))}`;
}

async function decryptInviteCode(env: Env, stored: string | null): Promise<string | null> {
  if (!stored) return null;
  const key = await inviteKey(env);
  if (!key) return null;
  try {
    const [version, ivB64, ctB64] = stored.split(".");
    if (version !== "v1" || !ivB64 || !ctB64) return null;
    const pt = await crypto.subtle.decrypt(
      { name: "AES-GCM", iv: fromB64(ivB64) as BufferSource },
      key,
      fromB64(ctB64) as BufferSource,
    );
    return new TextDecoder().decode(pt);
  } catch {
    return null;
  }
}

// Best-effort per-isolate throttling for code guessing (preview/join).
// Cold starts reset it; the 6-char space plus this throttle is the v1 guard.
const attempts = new Map<string, { n: number; start: number }>();
function rateOk(key: string, max = 10, windowMs = 60_000): boolean {
  const t = nowMs();
  if (attempts.size > 10000) attempts.clear();
  const cur = attempts.get(key);
  if (!cur || t - cur.start > windowMs) {
    attempts.set(key, { n: 1, start: t });
    return true;
  }
  if (cur.n >= max) return false;
  cur.n += 1;
  return true;
}

// ---------------------------------------------------------------------------
// Snapshot sync: PUT /persons/:id  (create-or-resync, owner device)
// Body: { opId, person:{name,mobile,currency,archived}, entries:[...] }
// The Worker recomputes every aggregate from the stored rows inside one
// atomic batch; the client never sends totals, versions or authorship.
// ---------------------------------------------------------------------------

interface InEntry {
  id: string;
  typeCode: number; // 1 Receive, 2 Send
  amount: number;
  note: string;
  timefilled: number;
  timereal: number;
  category: string;
  categoryIcon: string;
}

const PERSON_KEYS = new Set(["name", "mobile", "currency", "archived", "sharedAsMe"]);
const ENTRY_KEYS = new Set([
  "id", "type", "amountMinor", "note", "timefilled", "timereal", "category", "categoryIcon",
]);

function hasOnlyKeys(obj: any, allowed: Set<string>): boolean {
  return obj !== null && typeof obj === "object" && Object.keys(obj).every((k) => allowed.has(k));
}

function parseEntry(e: any): InEntry | null {
  if (!hasOnlyKeys(e, ENTRY_KEYS)) return null;
  if (typeof e.id !== "string" || e.id.length === 0 || e.id.length > 64) return null;
  if (e.type !== "Send" && e.type !== "Receive") return null;
  if (!Number.isSafeInteger(e.amountMinor) || e.amountMinor <= 0) return null;
  if (typeof e.note !== "string" || e.note.length > 1000) return null;
  if (!Number.isSafeInteger(e.timefilled) || e.timefilled < 0) return null;
  if (!Number.isSafeInteger(e.timereal) || e.timereal < 0) return null;
  if (typeof e.category !== "string" || e.category.length > 100) return null;
  if (typeof e.categoryIcon !== "string" || e.categoryIcon.length > 100) return null;
  return {
    id: e.id,
    typeCode: e.type === "Receive" ? 1 : 2,
    amount: e.amountMinor,
    note: e.note,
    timefilled: e.timefilled,
    timereal: e.timereal,
    category: e.category,
    categoryIcon: e.categoryIcon,
  };
}

function parseSnapshot(body: any): { opId: string; person: any; entries: InEntry[] } | null {
  if (!body || typeof body !== "object") return null;
  const p = body.person;
  if (!hasOnlyKeys(p, PERSON_KEYS)) return null;
  if (typeof p.name !== "string" || p.name.trim().length === 0 || p.name.length > 100) return null;
  if (typeof p.mobile !== "string" || p.mobile.length > 32) return null;
  if (typeof p.currency !== "string" || p.currency.length > 8) return null;
  if (p.archived !== undefined && typeof p.archived !== "boolean") return null;
  if (p.sharedAsMe !== undefined && typeof p.sharedAsMe !== "boolean") return null;
  if (!Array.isArray(body.entries) || body.entries.length > 5000) return null;
  const entries: InEntry[] = [];
  for (const e of body.entries) {
    const parsedEntry = parseEntry(e);
    if (!parsedEntry) return null;
    entries.push(parsedEntry);
  }
  const opId = typeof body.opId === "string" && body.opId.length > 0 && body.opId.length <= 64
    ? body.opId
    : crypto.randomUUID();
  return { opId, person: p, entries };
}

const quotaGuardSql = `EXISTS (SELECT 1 FROM users u CROSS JOIN config c WHERE u.uid = ? AND c.id = 1 AND u.synced_person_count <= COALESCE(u.person_limit_override, c.default_person_limit))`;
const ownerGuardSql = `EXISTS (SELECT 1 FROM members WHERE person_id = ? AND uid = ? AND role = 'owner')`;

/** Persons aggregates: subtract the stored entry's contribution, add the new one. */
function aggUpdateStmt(db: D1Database, personId: string, actor: string, entryId: string,
                       newType: number, newAmount: number, now: number, opId: string,
                       guardSql: string, guardBinds: any[]) {
  const recvAdd = newType === 1 ? newAmount : 0;
  const sentAdd = newType === 2 ? newAmount : 0;
  const recvCountAdd = newType === 1 ? 1 : 0;
  const sentCountAdd = newType === 2 ? 1 : 0;
  return stmt(
    db,
    `UPDATE persons SET
       recv_total_minor = recv_total_minor
         - COALESCE((SELECT CASE WHEN type = 1 AND deleted_at IS NULL THEN amount_minor ELSE 0 END FROM entries WHERE id = ?), 0) + ?,
       sent_total_minor = sent_total_minor
         - COALESCE((SELECT CASE WHEN type = 2 AND deleted_at IS NULL THEN amount_minor ELSE 0 END FROM entries WHERE id = ?), 0) + ?,
       recv_count = recv_count
         - COALESCE((SELECT CASE WHEN type = 1 AND deleted_at IS NULL THEN 1 ELSE 0 END FROM entries WHERE id = ?), 0) + ?,
       sent_count = sent_count
         - COALESCE((SELECT CASE WHEN type = 2 AND deleted_at IS NULL THEN 1 ELSE 0 END FROM entries WHERE id = ?), 0) + ?,
       version = version + 1, updated_at = ?, last_op_id = ?
     WHERE id = ? AND deleted_at IS NULL
       AND ${guardSql}
       AND (SELECT last_op_id FROM entries WHERE id = ?) IS NOT ?`,
    entryId, recvAdd, entryId, sentAdd, entryId, recvCountAdd, entryId, sentCountAdd,
    now, opId, personId, ...guardBinds, entryId, opId,
  );
}

function revisionStmt(db: D1Database, personId: string, actor: string, old: Row, action: string, now: number) {
  return stmt(
    db,
    `INSERT INTO entry_revisions (id, entry_id, person_id, actor_uid, action,
       prev_type, prev_amount_minor, prev_note, prev_timefilled, prev_timereal,
       prev_category, prev_category_icon, prev_deleted_at, created_at)
     VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)`,
    crypto.randomUUID(), old.id, personId, actor, action,
    old.type, old.amount_minor, old.note, old.timefilled, old.timereal,
    old.category, old.category_icon, old.deleted_at, now,
  );
}

function entryUpsertStmt(db: D1Database, personId: string, actor: string, e: InEntry, now: number, opId: string,
                         guardSql: string, guardBinds: any[]) {
  return stmt(
    db,
    `INSERT INTO entries (id, person_id, type, amount_minor, note, timefilled, timereal,
       category, category_icon, created_by, updated_by, version, deleted_at, last_op_id, created_at, updated_at)
     SELECT ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, (SELECT version FROM persons WHERE id = ?), NULL, ?, ?, ?
     WHERE ${guardSql}
     ON CONFLICT(id) DO UPDATE SET
       type = excluded.type, amount_minor = excluded.amount_minor, note = excluded.note,
       timefilled = excluded.timefilled, timereal = excluded.timereal,
       category = excluded.category, category_icon = excluded.category_icon,
       updated_by = excluded.updated_by, version = excluded.version,
       deleted_at = NULL, last_op_id = excluded.last_op_id, updated_at = excluded.updated_at
     WHERE entries.person_id = excluded.person_id`,
    e.id, personId, e.typeCode, e.amount, e.note, e.timefilled, e.timereal,
    e.category, e.categoryIcon, actor, actor, personId, opId, now, now, ...guardBinds,
  );
}

async function handleSnapshot(db: D1Database, user: AuthUser, personId: string, body: any): Promise<Response> {
  const parsed = parseSnapshot(body);
  if (!parsed) return json({ error: "invalid_body" }, 400);
  const { opId, person: p, entries } = parsed;
  await upsertUser(db, user);
  const now = nowMs();

  const existing = await firstRow(db, `SELECT * FROM persons WHERE id = ?`, personId);
  // A tombstoned person (sync was turned off) can be resurrected by its owner
  // re-enabling sync: members/entries rows are retained, counts are restored.
  const resurrecting = !!existing && existing.deleted_at !== null;

  const stmts: any[] = [];

  if (!existing) {
    const q = await getQuota(db, user.uid);
    if (q.count >= q.limit) return json({ error: "quota_full", syncedPersonCount: q.count, effectiveLimit: q.limit }, 403);
    // Quota increment first; the inserts below only proceed when it landed
    // (matched via last_quota_op_id), all inside this one atomic batch.
    stmts.push(stmt(
      db,
      `UPDATE users SET synced_person_count = synced_person_count + 1, last_quota_op_id = ?, updated_at = ?
       WHERE uid = ? AND synced_person_count < COALESCE(person_limit_override, (SELECT default_person_limit FROM config WHERE id = 1))
         AND NOT EXISTS (SELECT 1 FROM members WHERE person_id = ? AND uid = ?)`,
      opId, now, user.uid, personId, user.uid,
    ));
    stmts.push(stmt(
      db,
      `INSERT INTO persons (id, owner_uid, name, mobile, currency, archived, shared_as_me, version, created_at, updated_at)
       SELECT ?, ?, ?, ?, ?, ?, 1, 1, ?, ?
       WHERE EXISTS (SELECT 1 FROM users WHERE uid = ? AND last_quota_op_id = ?)
       ON CONFLICT(id) DO NOTHING`,
      personId, user.uid, p.name, p.mobile, p.currency, 0, now, now, user.uid, opId,
    ));
    stmts.push(stmt(
      db,
      `INSERT INTO members (person_id, uid, role, can_create, edit_scope, can_manage_members, muted, joined_at, invited_by)
       SELECT ?, ?, 'owner', 1, 2, 1, 0, ?, NULL
       WHERE EXISTS (SELECT 1 FROM users WHERE uid = ? AND last_quota_op_id = ?)
       ON CONFLICT(person_id, uid) DO NOTHING`,
      personId, user.uid, now, user.uid, opId,
    ));
  } else {
    const membership = await getMembership(db, personId, user.uid);
    if (!membership) return json({ error: "forbidden" }, 403);
    if (membership.role !== "owner") return json({ error: "owner_only_snapshot" }, 403);
    const gate = await quotaGate(db, user.uid);
    if (gate) return gate;
    if (resurrecting) {
      const q = await getQuota(db, user.uid);
      if (q.count >= q.limit) return json({ error: "quota_full", syncedPersonCount: q.count, effectiveLimit: q.limit }, 403);
      // Restore every current member's synced-person count (unsync decremented all).
      stmts.push(stmt(
        db,
        `UPDATE users SET synced_person_count = synced_person_count + 1, updated_at = ?
         WHERE uid IN (SELECT uid FROM members WHERE person_id = ?)
           AND EXISTS (SELECT 1 FROM members WHERE person_id = ? AND uid = ? AND role = 'owner')`,
        now, personId, personId, user.uid,
      ));
    }
    stmts.push(stmt(
      db,
      `UPDATE persons SET name = ?, mobile = ?, currency = ?, shared_as_me = 1, deleted_at = NULL,
         version = version + 1, updated_at = ?
       WHERE id = ?
         AND EXISTS (SELECT 1 FROM members WHERE person_id = ? AND uid = ? AND role = 'owner')`,
      p.name, p.mobile, p.currency, now, personId, personId, user.uid,
    ));
  }

  const oldEntries = existing
    ? await allRows(db, `SELECT * FROM entries WHERE person_id = ?`, personId)
    : [];
  const oldById = new Map(oldEntries.map((r) => [r.id, r] as const));
  const incomingIds = new Set(entries.map((e) => e.id));

  for (const e of entries) {
    const old = oldById.get(e.id);
    const changed = !old
      || old.type !== e.typeCode || Number(old.amount_minor) !== e.amount
      || old.note !== e.note || Number(old.timefilled) !== e.timefilled
      || Number(old.timereal) !== e.timereal || old.category !== e.category
      || old.category_icon !== e.categoryIcon || old.deleted_at !== null;
    if (!changed) continue; // idempotent re-sync: identical rows cost no writes
    if (old) stmts.push(revisionStmt(db, personId, user.uid, old, "update", now));
    stmts.push(aggUpdateStmt(db, personId, user.uid, e.id, e.typeCode, e.amount, now, opId, ownerGuardSql, [personId, user.uid]));
    stmts.push(entryUpsertStmt(db, personId, user.uid, e, now, opId, ownerGuardSql, [personId, user.uid]));
  }
  // Entries present on the server but absent from this snapshot were deleted
  // on the syncing device: tombstone them (snapshot is owner-only, v1).
  for (const old of oldEntries) {
    if (incomingIds.has(old.id) || old.deleted_at !== null) continue;
    stmts.push(revisionStmt(db, personId, user.uid, old, "delete", now));
    stmts.push(aggUpdateStmt(db, personId, user.uid, old.id, 0, 0, now, opId, ownerGuardSql, [personId, user.uid]));
    stmts.push(stmt(
      db,
      `UPDATE entries SET deleted_at = ?, updated_by = ?, version = (SELECT version FROM persons WHERE id = ?),
         last_op_id = ?, updated_at = ?
       WHERE id = ? AND person_id = ? AND deleted_at IS NULL`,
      now, user.uid, personId, opId, now, old.id, personId,
    ));
  }

  if (stmts.length > 0) await db.batch(stmts);

  const fresh = await firstRow(db, `SELECT p.*, o.name AS owner_name, o.photo_url AS owner_photo_url FROM persons p LEFT JOIN users o ON o.uid = p.owner_uid WHERE p.id = ? AND p.deleted_at IS NULL`, personId);
  if (!fresh) return json({ error: "quota_full" }, 403); // lost a quota race at creation
  return json({ person: serializePerson(fresh), appliedEntries: entries.length });
}

// ---------------------------------------------------------------------------
// FCM push: one tiny data message per other member's device. The phone wakes,
// pulls just that person's delta (one indexed query), then notifies locally.
// ---------------------------------------------------------------------------

const b64urlEncode = (bytes: Uint8Array): string =>
  toB64(bytes).replace(/\+/g, "-").replace(/\//g, "_").replace(/=+$/, "");

let fcmTokenCache: { email: string; token: string; exp: number } | null = null;

async function getFcmAccessToken(sa: any): Promise<string | null> {
  try {
    if (!sa?.client_email || !sa?.private_key) return null;
    const nowSec = Math.floor(nowMs() / 1000);
    if (fcmTokenCache && fcmTokenCache.email === sa.client_email && fcmTokenCache.exp > nowSec + 60) {
      return fcmTokenCache.token;
    }
    const der = fromB64(String(sa.private_key).replace(/-----BEGIN PRIVATE KEY-----/, "").replace(/-----END PRIVATE KEY-----/, "").replace(/\s+/g, ""));
    const key = await crypto.subtle.importKey(
      "pkcs8",
      der as BufferSource,
      { name: "RSASSA-PKCS1-v1_5", hash: "SHA-256" },
      false,
      ["sign"],
    );
    const enc = new TextEncoder();
    const head = b64urlEncode(enc.encode(JSON.stringify({ alg: "RS256", typ: "JWT" })));
    const claim = b64urlEncode(enc.encode(JSON.stringify({
      iss: sa.client_email,
      scope: "https://www.googleapis.com/auth/firebase.messaging",
      aud: "https://oauth2.googleapis.com/token",
      iat: nowSec,
      exp: nowSec + 3600,
    })));
    const sig = await crypto.subtle.sign("RSASSA-PKCS1-v1_5", key, enc.encode(`${head}.${claim}`));
    const assertion = `${head}.${claim}.${b64urlEncode(new Uint8Array(sig))}`;
    const res = await fetch("https://oauth2.googleapis.com/token", {
      method: "POST",
      headers: { "content-type": "application/x-www-form-urlencoded" },
      body: new URLSearchParams({
        grant_type: "urn:ietf:params:oauth:grant-type:jwt-bearer",
        assertion,
      }).toString(),
    });
    if (!res.ok) return null;
    const data: any = await res.json();
    if (typeof data.access_token !== "string") return null;
    fcmTokenCache = { email: sa.client_email, token: data.access_token, exp: nowSec + Number(data.expires_in ?? 3600) };
    return data.access_token;
  } catch {
    return null;
  }
}

async function sendEntryPush(
  env: Env,
  db: D1Database,
  personId: string,
  actor: AuthUser,
  entryId: string,
  versionHint: number,
): Promise<void> {
  const saRaw = env.FIREBASE_SERVICE_ACCOUNT;
  if (!saRaw) return;
  let sa: any;
  try {
    sa = JSON.parse(saRaw);
  } catch {
    return;
  }
  const access = await getFcmAccessToken(sa);
  if (!access) return;
  const members = await allRows(
    db,
    `SELECT uid FROM members WHERE person_id = ? AND uid <> ? AND muted = 0`,
    personId, actor.uid,
  );
  if (members.length === 0) return;
  const uids = members.map((r) => r.uid as string);
  const deviceRows = await allRows(
    db,
    `SELECT token FROM devices WHERE uid IN (${uids.map(() => "?").join(",")})`,
    ...uids,
  );
  if (deviceRows.length === 0) return;
  const project = (sa.project_id as string) || env.FIREBASE_PROJECT_ID || "akk-brodue";
  const actorLabel = actor.name ?? actor.email ?? "Someone";
  await Promise.all(deviceRows.map(async (d) => {
    try {
      const res = await fetch(`https://fcm.googleapis.com/v1/projects/${project}/messages:send`, {
        method: "POST",
        headers: { authorization: `Bearer ${access}`, "content-type": "application/json" },
        body: JSON.stringify({
          message: {
            token: d.token,
            data: {
              kind: "entry_changed",
              personId,
              entryId,
              versionHint: String(versionHint),
              actorName: actorLabel,
            },
            android: { priority: "high", collapse_key: personId },
          },
        }),
      });
      if (res.status === 404) {
        // Token no longer registered with FCM: prune it (one-time cleanup).
        await stmt(db, `DELETE FROM devices WHERE token = ?`, d.token).run().catch(() => {});
      }
    } catch {
      // Push is best-effort: receivers also pull on open / next launch.
    }
  }));
}

// ---------------------------------------------------------------------------
// Delta ops: POST /persons/:id/ops { opId, ops:[{action, entry|entryId}] }
// One entry per op; aggregates move atomically per op; push wakes receivers.
// ---------------------------------------------------------------------------

function revisionSelectStmt(db: D1Database, personId: string, actor: string, entryId: string,
                            action: string, now: number, opId: string, guardSql: string, guardBinds: any[]) {
  return stmt(
    db,
    `INSERT INTO entry_revisions (id, entry_id, person_id, actor_uid, action,
       prev_type, prev_amount_minor, prev_note, prev_timefilled, prev_timereal,
       prev_category, prev_category_icon, prev_deleted_at, created_at)
     SELECT ?, id, person_id, ?, ?, type, amount_minor, note, timefilled, timereal,
       category, category_icon, deleted_at, ?
     FROM entries
     WHERE id = ? AND person_id = ?
       AND (SELECT last_op_id FROM entries WHERE id = ?) IS NOT ?
       AND ${guardSql}`,
    crypto.randomUUID(), actor, action, now, entryId, personId, entryId, opId, ...guardBinds,
  );
}

interface OpsContext {
  waitUntil(promise: Promise<any>): void;
}

async function handleOps(
  db: D1Database,
  env: Env,
  ctx: OpsContext | undefined,
  user: AuthUser,
  personId: string,
  body: any,
): Promise<Response> {
  if (!body || !Array.isArray(body.ops) || body.ops.length === 0 || body.ops.length > 100) {
    return json({ error: "invalid_ops" }, 400);
  }
  type Op = { action: "upsert"; entry: InEntry } | { action: "delete"; entryId: string };
  const ops: Op[] = [];
  for (const raw of body.ops) {
    if (raw?.action === "upsert") {
      const entry = parseEntry(raw.entry);
      if (!entry) return json({ error: "invalid_entry" }, 400);
      ops.push({ action: "upsert", entry });
    } else if (raw?.action === "delete") {
      if (typeof raw.entryId !== "string" || raw.entryId.length === 0 || raw.entryId.length > 64) {
        return json({ error: "invalid_entry_id" }, 400);
      }
      ops.push({ action: "delete", entryId: raw.entryId });
    } else {
      return json({ error: "invalid_op_action" }, 400);
    }
  }
  const opId = typeof body.opId === "string" && body.opId.length > 0 && body.opId.length <= 64
    ? body.opId
    : crypto.randomUUID();
  await upsertUser(db, user);

  const person = await firstRow(db, `SELECT id, deleted_at FROM persons WHERE id = ?`, personId);
  if (!person || person.deleted_at !== null) return json({ error: "not_found" }, 404);
  const membership = await getMembership(db, personId, user.uid);
  if (!membership) return json({ error: "forbidden" }, 403);
  const gate = await quotaGate(db, user.uid);
  if (gate) return gate;

  const upsertGuard = {
    sql: `EXISTS (SELECT 1 FROM members m WHERE m.person_id = ? AND m.uid = ? AND (
             m.role = 'owner' OR m.edit_scope = 2
             OR (m.edit_scope = 1 AND EXISTS (SELECT 1 FROM entries oe WHERE oe.id = ? AND oe.created_by = ?))
             OR (m.can_create = 1 AND NOT EXISTS (SELECT 1 FROM entries oe WHERE oe.id = ?))
           )) AND ${quotaGuardSql}`,
    bindsFor: (entryId: string) => [personId, user.uid, entryId, user.uid, entryId, user.uid],
  };
  const deleteGuard = {
    sql: `EXISTS (SELECT 1 FROM members m WHERE m.person_id = ? AND m.uid = ? AND (
             m.role = 'owner' OR m.edit_scope = 2
             OR (m.edit_scope = 1 AND EXISTS (SELECT 1 FROM entries oe WHERE oe.id = ? AND oe.created_by = ?))
           )) AND ${quotaGuardSql}`,
    bindsFor: (entryId: string) => [personId, user.uid, entryId, user.uid, user.uid],
  };

  const now = nowMs();
  const stmts: any[] = [];
  const aggIndexes: number[] = [];
  const opEntryIds: string[] = [];
  for (const op of ops) {
    if (op.action === "upsert") {
      const e = op.entry;
      const g = { sql: upsertGuard.sql, binds: upsertGuard.bindsFor(e.id) };
      stmts.push(revisionSelectStmt(db, personId, user.uid, e.id, "update", now, opId, g.sql, g.binds));
      aggIndexes.push(stmts.length);
      stmts.push(aggUpdateStmt(db, personId, user.uid, e.id, e.typeCode, e.amount, now, opId, g.sql, g.binds));
      stmts.push(entryUpsertStmt(db, personId, user.uid, e, now, opId, g.sql, g.binds));
      opEntryIds.push(e.id);
    } else {
      const g = { sql: deleteGuard.sql, binds: deleteGuard.bindsFor(op.entryId) };
      stmts.push(revisionSelectStmt(db, personId, user.uid, op.entryId, "delete", now, opId, g.sql, g.binds));
      aggIndexes.push(stmts.length);
      stmts.push(aggUpdateStmt(db, personId, user.uid, op.entryId, 0, 0, now, opId, g.sql, g.binds));
      stmts.push(stmt(
        db,
        `UPDATE entries SET deleted_at = ?, updated_by = ?, version = (SELECT version FROM persons WHERE id = ?),
           last_op_id = ?, updated_at = ?
         WHERE id = ? AND person_id = ? AND deleted_at IS NULL AND ${g.sql}`,
        now, user.uid, personId, opId, now, op.entryId, personId, ...g.binds,
      ));
      opEntryIds.push(op.entryId);
    }
  }

  const results = stmts.length > 0 ? await db.batch(stmts) : [];
  let applied = 0;
  let firstAppliedEntryId: string | null = null;
  aggIndexes.forEach((stmtIndex, i) => {
    const changes = Number((results[stmtIndex] as any)?.meta?.changes ?? 0);
    if (changes > 0) {
      applied += 1;
      if (firstAppliedEntryId === null) firstAppliedEntryId = opEntryIds[i];
    }
  });

  const fresh = await firstRow(db, `SELECT version FROM persons WHERE id = ? AND deleted_at IS NULL`, personId);
  if (!fresh) return json({ error: "not_found" }, 404);
  if (applied > 0 && firstAppliedEntryId !== null) {
    const push = sendEntryPush(env, db, personId, user, firstAppliedEntryId, Number(fresh.version)).catch(() => {});
    if (ctx) ctx.waitUntil(push);
    else await push;
  }
  return json({ version: Number(fresh.version), applied, rejected: ops.length - applied });
}

// ---------------------------------------------------------------------------
// Router
// ---------------------------------------------------------------------------

async function handle(req: Request, env: Env, ctx?: ExecutionContext): Promise<Response> {
  const db = env.DB;
  const url = new URL(req.url);
  const seg = url.pathname.split("/").filter(Boolean).map(decodeURIComponent);
  const method = req.method.toUpperCase();

  if (method === "GET" && seg.length === 1 && seg[0] === "health") {
    return json({ ok: true });
  }

  // Admin endpoints: shared-secret header, never exposed to the app.
  if (seg[0] === "admin") {
    if (!env.ADMIN_TOKEN) return json({ error: "admin_not_configured" }, 503);
    if (req.headers.get("x-admin-token") !== env.ADMIN_TOKEN) return json({ error: "unauthorized" }, 401);
    const body: any = await req.json().catch(() => null);
    if (method === "PATCH" && seg.length === 2 && seg[1] === "config") {
      const v = body?.defaultPersonLimit;
      if (!Number.isSafeInteger(v) || v < 1 || v > 100000) return json({ error: "invalid_limit" }, 400);
      await stmt(db, `UPDATE config SET default_person_limit = ? WHERE id = 1`, v).run();
      return json({ defaultPersonLimit: v });
    }
    if (method === "PATCH" && seg.length === 4 && seg[1] === "users" && seg[3] === "limit") {
      const v = body?.limit;
      if (!(v === null || (Number.isSafeInteger(v) && v >= 1 && v <= 100000))) {
        return json({ error: "invalid_limit" }, 400);
      }
      const res = await stmt(db, `UPDATE users SET person_limit_override = ? WHERE uid = ?`, v, seg[2]).run();
      if (!res.meta.changes) return json({ error: "user_not_found" }, 404);
      return json({ uid: seg[2], limit: v });
    }
    return json({ error: "not_found" }, 404);
  }

  const user = await requireAuth(req, env);
  if (!user) return json({ error: "unauthorized" }, 401);

  // POST /auth/register { deviceToken? } — upsert profile (+ register device)
  if (method === "POST" && seg.length === 2 && seg[0] === "auth" && seg[1] === "register") {
    await upsertUser(db, user);
    const body: any = await req.json().catch(() => null);
    if (typeof body?.deviceToken === "string" && body.deviceToken.length > 0 && body.deviceToken.length <= 512) {
      await stmt(
        db,
        `INSERT INTO devices (token, uid, updated_at) VALUES (?, ?, ?)
         ON CONFLICT(token) DO UPDATE SET uid = excluded.uid, updated_at = excluded.updated_at
         WHERE devices.uid IS NOT excluded.uid`,
        body.deviceToken, user.uid, nowMs(),
      ).run();
    }
    const q = await getQuota(db, user.uid);
    return json({
      uid: user.uid,
      profile: { name: user.name, email: user.email, photoUrl: user.picture },
      quota: { syncedPersonCount: q.count, effectiveLimit: q.limit, overLimit: q.over },
    });
  }

  // GET /me/quota
  if (method === "GET" && seg.length === 2 && seg[0] === "me" && seg[1] === "quota") {
    await upsertUser(db, user);
    const q = await getQuota(db, user.uid);
    return json({ syncedPersonCount: q.count, effectiveLimit: q.limit, overLimit: q.over });
  }

  // PUT/DELETE /devices { token }
  if (seg.length === 1 && seg[0] === "devices" && (method === "PUT" || method === "DELETE")) {
    const body: any = await req.json().catch(() => null);
    const token = body?.token;
    if (typeof token !== "string" || token.length === 0 || token.length > 512) {
      return json({ error: "invalid_token" }, 400);
    }
    if (method === "PUT") {
      await stmt(
        db,
        `INSERT INTO devices (token, uid, updated_at) VALUES (?, ?, ?)
         ON CONFLICT(token) DO UPDATE SET uid = excluded.uid, updated_at = excluded.updated_at
         WHERE devices.uid IS NOT excluded.uid`,
        token, user.uid, nowMs(),
      ).run();
    } else {
      await stmt(db, `DELETE FROM devices WHERE token = ? AND uid = ?`, token, user.uid).run();
    }
    return json({ ok: true });
  }

  // POST /join/preview { code } — minimal public preview for a valid code
  if (method === "POST" && seg.length === 2 && seg[0] === "join" && seg[1] === "preview") {
    if (!rateOk(`preview:${user.uid}`)) return json({ error: "rate_limited" }, 429);
    const body: any = await req.json().catch(() => null);
    const code = typeof body?.code === "string" ? normalizeCode(body.code) : "";
    if (code.length !== 6) return json({ error: "invalid_code" }, 404);
    const hash = await sha256Hex(code);
    const row = await firstRow(
      db,
      `SELECT p.id, p.name, p.currency,
              (p.recv_total_minor - p.sent_total_minor) AS balance_minor,
              o.name AS owner_name, o.photo_url AS owner_photo_url
       FROM persons p JOIN users o ON o.uid = p.owner_uid
       WHERE p.invite_code_hash = ? AND p.deleted_at IS NULL`,
      hash,
    );
    if (!row) return json({ error: "invalid_code" }, 404);
    const mine = await getMembership(db, row.id, user.uid);
    return json({
      personId: row.id,
      groupName: row.name,
      currency: row.currency,
      balanceMinor: Number(row.balance_minor),
      ownerName: row.owner_name ?? null,
      ownerPhotoUrl: row.owner_photo_url ?? null,
      alreadyMember: mine !== null,
    });
  }

  // POST /join { code } — join as viewer (quota-guarded, atomic)
  if (method === "POST" && seg.length === 1 && seg[0] === "join") {
    if (!rateOk(`join:${user.uid}`)) return json({ error: "rate_limited" }, 429);
    await upsertUser(db, user);
    const body: any = await req.json().catch(() => null);
    const code = typeof body?.code === "string" ? normalizeCode(body.code) : "";
    if (code.length !== 6) return json({ error: "invalid_code" }, 404);
    const hash = await sha256Hex(code);
    const person = await firstRow(
      db,
      `SELECT id FROM persons WHERE invite_code_hash = ? AND deleted_at IS NULL`,
      hash,
    );
    if (!person) return json({ error: "invalid_code" }, 404);
    const personId = person.id as string;
    const existing = await getMembership(db, personId, user.uid);
    if (existing) return json({ personId, alreadyMember: true });

    const opId = crypto.randomUUID();
    const now = nowMs();
    const gate = await quotaGate(db, user.uid);
    if (gate) return gate;
    await db.batch([
      stmt(
        db,
        `UPDATE users SET synced_person_count = synced_person_count + 1, last_quota_op_id = ?, updated_at = ?
         WHERE uid = ? AND synced_person_count < COALESCE(person_limit_override, (SELECT default_person_limit FROM config WHERE id = 1))`,
        opId, now, user.uid,
      ),
      stmt(
        db,
        `INSERT INTO members (person_id, uid, role, can_create, edit_scope, can_manage_members, muted, joined_at, invited_by)
         SELECT ?, ?, 'member', 0, 0, 0, 0, ?, NULL
         WHERE EXISTS (SELECT 1 FROM users WHERE uid = ? AND last_quota_op_id = ?)
           AND NOT EXISTS (SELECT 1 FROM members WHERE person_id = ? AND uid = ?)
         ON CONFLICT(person_id, uid) DO NOTHING`,
        personId, user.uid, now, user.uid, opId, personId, user.uid,
      ),
      stmt(
        db,
        `UPDATE persons SET version = version + 1, updated_at = ?
         WHERE id = ? AND EXISTS (SELECT 1 FROM members WHERE person_id = ? AND uid = ?)`,
        now, personId, personId, user.uid,
      ),
    ]);
    const joined = await getMembership(db, personId, user.uid);
    if (!joined) return json({ error: "quota_full" }, 403);
    return json({ personId, alreadyMember: false, membership: serializeMembership(joined) });
  }

  // GET /persons — my synced groups (with my role/permissions + derived balance)
  if (method === "GET" && seg.length === 1 && seg[0] === "persons") {
    await upsertUser(db, user);
    const gate = await quotaGate(db, user.uid);
    if (gate) return gate;
    const rows = await allRows(
      db,
      `SELECT p.*, m.role, m.can_create, m.edit_scope, m.can_manage_members, m.muted, m.joined_at,
              o.name AS owner_name, o.photo_url AS owner_photo_url
       FROM members m JOIN persons p ON p.id = m.person_id
       LEFT JOIN users o ON o.uid = p.owner_uid
       WHERE m.uid = ? AND p.deleted_at IS NULL
       ORDER BY p.updated_at DESC`,
      user.uid,
    );
    return json({
      persons: rows.map((r) => ({
        ...serializePerson(r),
        myMembership: serializeMembership({ ...r, uid: user.uid }),
      })),
    });
  }

  // PUT /persons/:id — snapshot sync (create or owner resync)
  if (method === "PUT" && seg.length === 2 && seg[0] === "persons") {
    const body: any = await req.json().catch(() => null);
    return handleSnapshot(db, user, seg[1], body);
  }

  // PATCH /persons/:id — owner-only person details (name/mobile/currency).
  // Archived is local-only and never stored/synced (accepted-and-ignored if sent).
  if (method === "PATCH" && seg.length === 2 && seg[0] === "persons") {
    const personId = seg[1];
    const body: any = await req.json().catch(() => null);
    const p = body?.person;
    if (!hasOnlyKeys(p, PERSON_KEYS)) return json({ error: "invalid_person" }, 400);
    if (typeof p.name !== "string" || p.name.trim().length === 0 || p.name.length > 100) return json({ error: "invalid_person" }, 400);
    if (typeof p.mobile !== "string" || p.mobile.length > 32) return json({ error: "invalid_person" }, 400);
    if (typeof p.currency !== "string" || p.currency.length > 8) return json({ error: "invalid_person" }, 400);
    if (p.archived !== undefined && typeof p.archived !== "boolean") return json({ error: "invalid_person" }, 400);
    if (p.sharedAsMe !== undefined && typeof p.sharedAsMe !== "boolean") return json({ error: "invalid_person" }, 400);
    await upsertUser(db, user);
    const membership = await getMembership(db, personId, user.uid);
    if (!membership) return json({ error: "forbidden" }, 403);
    if (membership.role !== "owner") return json({ error: "owner_only" }, 403);
    const gate = await quotaGate(db, user.uid);
    if (gate) return gate;
    const opId = typeof body.opId === "string" && body.opId.length > 0 && body.opId.length <= 64
      ? body.opId
      : crypto.randomUUID();
    const now = nowMs();
    const res = await stmt(
      db,
      `UPDATE persons SET name = ?, mobile = ?, currency = ?, shared_as_me = COALESCE(?, shared_as_me), version = version + 1,
         updated_at = ?, last_op_id = ?
       WHERE id = ? AND deleted_at IS NULL AND ${ownerGuardSql}
         AND last_op_id IS NOT ?`,
      p.name, p.mobile, p.currency, p.sharedAsMe === undefined ? null : p.sharedAsMe ? 1 : 0, now, opId, personId, personId, user.uid, opId,
    ).run();
    const fresh = await firstRow(db, `SELECT p.*, o.name AS owner_name, o.photo_url AS owner_photo_url FROM persons p LEFT JOIN users o ON o.uid = p.owner_uid WHERE p.id = ? AND p.deleted_at IS NULL`, personId);
    if (!fresh) return json({ error: "not_found" }, 404);
    // applied=false means this exact op already landed (response was lost).
    return json({ person: serializePerson(fresh), applied: (res.meta.changes ?? 0) > 0 });
  }

  if (seg[0] === "persons" && seg.length >= 3) {
    const personId = seg[1];
    const action = seg[2];

    // POST /persons/:id/ops — delta entry ops (upsert/delete) with push wake-up
    if (method === "POST" && action === "ops" && seg.length === 3) {
      const body: any = await req.json().catch(() => null);
      return handleOps(db, env, ctx, user, personId, body);
    }

    // GET /persons/:id/sync?since=V — delta pull for one group
    if (method === "GET" && action === "sync") {
      const gate = await quotaGate(db, user.uid);
      if (gate) return gate;
      const membership = await getMembership(db, personId, user.uid);
      if (!membership) return json({ error: "forbidden" }, 403);
      const sinceRaw = Number(url.searchParams.get("since") ?? "0");
      const since = Number.isSafeInteger(sinceRaw) && sinceRaw >= 0 ? sinceRaw : 0;
      const person = await firstRow(db, `SELECT p.*, o.name AS owner_name, o.photo_url AS owner_photo_url FROM persons p LEFT JOIN users o ON o.uid = p.owner_uid WHERE p.id = ? AND p.deleted_at IS NULL`, personId);
      if (!person) return json({ error: "not_found" }, 404);
      const entryRows = await allRows(
        db,
        `SELECT * FROM entries
         WHERE person_id = ? AND version > ? ORDER BY version ASC LIMIT 501`,
        personId, since,
      );
      const hasMore = entryRows.length > 500;
      const page = hasMore ? entryRows.slice(0, 500) : entryRows;
      // Author/editor identities are fetched once per distinct user instead
      // of probing the users table twice for every entry row.
      const authorIds = [...new Set(page.flatMap((r) =>
        [r.created_by, r.updated_by].filter((v) => typeof v === "string" && v.length > 0),
      ))] as string[];
      const usersById = new Map<string, Row>();
      for (let i = 0; i < authorIds.length; i += 500) {
        const chunk = authorIds.slice(i, i + 500);
        const rows = await allRows(
          db,
          `SELECT uid, name, photo_url FROM users WHERE uid IN (${chunk.map(() => "?").join(",")})`,
          ...chunk,
        );
        rows.forEach((r) => usersById.set(r.uid, r));
      }
      const entries = page.map((r) => serializeEntry({
        ...r,
        author_name: usersById.get(r.created_by)?.name ?? null,
        author_photo_url: usersById.get(r.created_by)?.photo_url ?? null,
        editor_name: usersById.get(r.updated_by)?.name ?? null,
        editor_photo_url: usersById.get(r.updated_by)?.photo_url ?? null,
      }));
      return json({
        person: serializePerson(person),
        entries,
        hasMore,
        cursor: hasMore ? Number(page[page.length - 1].version) : Number(person.version),
        myMembership: serializeMembership(membership),
      });
    }

    // GET /persons/:id/members — profiles for every joined member
    if (method === "GET" && action === "members") {
      const gate = await quotaGate(db, user.uid);
      if (gate) return gate;
      const membership = await getMembership(db, personId, user.uid);
      if (!membership) return json({ error: "forbidden" }, 403);
      const rows = await allRows(
        db,
        `SELECT m.uid, m.role, m.can_create, m.edit_scope, m.can_manage_members, m.muted, m.joined_at,
                u.name, u.email, u.photo_url
         FROM members m LEFT JOIN users u ON u.uid = m.uid
         WHERE m.person_id = ?
         ORDER BY CASE WHEN m.role = 'owner' THEN 0 ELSE 1 END, m.joined_at ASC`,
        personId,
      );
      return json({
        members: rows.map((r) => ({
          ...serializeMembership(r),
          name: r.name ?? null,
          email: r.email ?? null,
          photoUrl: r.photo_url ?? null,
        })),
      });
    }

    // GET /persons/:id/invite — current code for owner/managers (decrypted)
    if (method === "GET" && action === "invite" && seg.length === 3) {
      const membership = await getMembership(db, personId, user.uid);
      const authorized = membership && (membership.role === "owner" || membership.can_manage_members === 1);
      if (!authorized) return json({ error: "forbidden" }, 403);
      const gate = await quotaGate(db, user.uid);
      if (gate) return gate;
      const person = await firstRow(
        db,
        `SELECT invite_code_hash, invite_code_encrypted, invite_generated_by, invite_generated_at
         FROM persons WHERE id = ? AND deleted_at IS NULL`,
        personId,
      );
      if (!person) return json({ error: "not_found" }, 404);
      const active = person.invite_code_hash !== null;
      return json({
        active,
        // Null when a code from before encrypted storage is active: the
        // owner must generate a new one (hash-only codes can't be shown).
        code: active ? await decryptInviteCode(env, person.invite_code_encrypted) : null,
        generatedBy: person.invite_generated_by ?? null,
        generatedAt: person.invite_generated_at ?? null,
      });
    }

    // POST /persons/:id/invite/regenerate | /invite/disable
    if (method === "POST" && action === "invite" && seg.length === 4) {
      const membership = await getMembership(db, personId, user.uid);
      const authorized = membership && (membership.role === "owner" || membership.can_manage_members === 1);
      if (!authorized) return json({ error: "forbidden" }, 403);
      const gate = await quotaGate(db, user.uid);
      if (gate) return gate;
      const now = nowMs();
      const managerGuard = `EXISTS (SELECT 1 FROM members WHERE person_id = ? AND uid = ? AND (role = 'owner' OR can_manage_members = 1))`;
      if (seg[3] === "regenerate") {
        const code = newInviteCode();
        const hash = await sha256Hex(code);
        const encrypted = await encryptInviteCode(env, code);
        if (!encrypted) return json({ error: "invite_storage_not_configured" }, 503);
        const res = await stmt(
          db,
          `UPDATE persons SET invite_code_hash = ?, invite_code_encrypted = ?, invite_generated_by = ?, invite_generated_at = ?,
             version = version + 1, updated_at = ?
           WHERE id = ? AND deleted_at IS NULL AND ${managerGuard}`,
          hash, encrypted, user.uid, now, now, personId, personId, user.uid,
        ).run();
        if (!res.meta.changes) return json({ error: "not_found" }, 404);
        return json({ code, personId }); // plaintext shown once, only here
      }
      if (seg[3] === "disable") {
        const res = await stmt(
          db,
          `UPDATE persons SET invite_code_hash = NULL, invite_code_encrypted = NULL, invite_generated_by = NULL, invite_generated_at = NULL,
             version = version + 1, updated_at = ?
           WHERE id = ? AND deleted_at IS NULL AND ${managerGuard}`,
          now, personId, personId, user.uid,
        ).run();
        if (!res.meta.changes) return json({ error: "not_found" }, 404);
        return json({ disabled: true, personId });
      }
      return json({ error: "not_found" }, 404);
    }

    // PATCH /persons/:id/members/:uid/permissions (owner only)
    if (method === "PATCH" && action === "members" && seg.length === 5 && seg[4] === "permissions") {
      const targetUid = seg[3];
      const body: any = await req.json().catch(() => null);
      const canCreate = body?.canCreate;
      const editScope = body?.editScope;
      const canManage = body?.canManageMembers;
      const validBool = (v: any) => v === true || v === false || v === 0 || v === 1;
      if (!validBool(canCreate) || !validBool(canManage) || ![0, 1, 2].includes(editScope)) {
        return json({ error: "invalid_permissions" }, 400);
      }
      const actor = await getMembership(db, personId, user.uid);
      if (!actor || actor.role !== "owner") return json({ error: "owner_only" }, 403);
      const gate = await quotaGate(db, user.uid);
      if (gate) return gate;
      const target = await getMembership(db, personId, targetUid);
      if (!target) return json({ error: "member_not_found" }, 404);
      if (target.role === "owner") return json({ error: "cannot_change_owner" }, 400);
      const now = nowMs();
      const ownerGuard = `EXISTS (SELECT 1 FROM members WHERE person_id = ? AND uid = ? AND role = 'owner')`;
      await db.batch([
        stmt(
          db,
          `UPDATE persons SET version = version + 1, updated_at = ?
           WHERE id = ? AND ${ownerGuard}
             AND EXISTS (SELECT 1 FROM members WHERE person_id = ? AND uid = ? AND role <> 'owner')`,
          now, personId, personId, user.uid, personId, targetUid,
        ),
        stmt(
          db,
          `UPDATE members SET can_create = ?, edit_scope = ?, can_manage_members = ?
           WHERE person_id = ? AND uid = ? AND role <> 'owner' AND ${ownerGuard}`,
          canCreate ? 1 : 0, editScope, canManage ? 1 : 0, personId, targetUid, personId, user.uid,
        ),
      ]);
      const updated = await getMembership(db, personId, targetUid);
      return json({ membership: updated ? serializeMembership(updated) : null });
    }

    // POST /persons/:id/members/:uid/remove (owner or manager; target not owner/self)
    if (method === "POST" && action === "members" && seg.length === 5 && seg[4] === "remove") {
      const targetUid = seg[3];
      if (targetUid === user.uid) return json({ error: "use_leave" }, 400);
      const actor = await getMembership(db, personId, user.uid);
      const authorized = actor && (actor.role === "owner" || actor.can_manage_members === 1);
      if (!authorized) return json({ error: "forbidden" }, 403);
      const gate = await quotaGate(db, user.uid);
      if (gate) return gate;
      const target = await getMembership(db, personId, targetUid);
      if (!target) return json({ error: "member_not_found" }, 404);
      if (target.role === "owner") return json({ error: "cannot_remove_owner" }, 400);
      const now = nowMs();
      const guard = `EXISTS (SELECT 1 FROM members a WHERE a.person_id = ? AND a.uid = ? AND (a.role = 'owner' OR a.can_manage_members = 1))
                     AND EXISTS (SELECT 1 FROM members t WHERE t.person_id = ? AND t.uid = ? AND t.role <> 'owner')`;
      await db.batch([
        stmt(db, `UPDATE persons SET version = version + 1, updated_at = ? WHERE id = ? AND ${guard}`,
          now, personId, personId, user.uid, personId, targetUid),
        stmt(db, `UPDATE users SET synced_person_count = synced_person_count - 1, updated_at = ?
           WHERE uid = ? AND synced_person_count > 0 AND ${guard}`,
           now, targetUid, personId, user.uid, personId, targetUid),
        stmt(db, `DELETE FROM members WHERE person_id = ? AND uid = ? AND role <> 'owner' AND ${guard}`,
          personId, targetUid, personId, user.uid, personId, targetUid),
      ]);
      return json({ removed: targetUid });
    }

    // POST /persons/:id/leave (any non-owner; always allowed, even over quota)
    if (method === "POST" && action === "leave" && seg.length === 3) {
      const membership = await getMembership(db, personId, user.uid);
      if (!membership) return json({ error: "forbidden" }, 403);
      if (membership.role === "owner") return json({ error: "owner_must_unsync" }, 400);
      const now = nowMs();
      const guard = `EXISTS (SELECT 1 FROM members WHERE person_id = ? AND uid = ? AND role <> 'owner')`;
      await db.batch([
        stmt(db, `UPDATE persons SET version = version + 1, updated_at = ? WHERE id = ? AND ${guard}`,
          now, personId, personId, user.uid),
        stmt(db, `UPDATE users SET synced_person_count = synced_person_count - 1, updated_at = ?
           WHERE uid = ? AND synced_person_count > 0 AND ${guard}`,
           now, user.uid, personId, user.uid),
        stmt(db, `DELETE FROM members WHERE person_id = ? AND uid = ? AND role <> 'owner'`,
          personId, user.uid),
      ]);
      const q = await getQuota(db, user.uid);
      return json({ left: personId, quota: { syncedPersonCount: q.count, effectiveLimit: q.limit, overLimit: q.over } });
    }

    // POST /persons/:id/unsync (owner; always allowed, even over quota)
    // Disable Sync permanently deletes ALL of this person's server data
    // (entries, revisions, memberships, person row) in one atomic batch.
    // The owner's device keeps its local copy; re-enabling sync later is a
    // fresh snapshot create. Legacy tombstoned rows (pre-hard-delete) are
    // also purged here, without decrementing counts twice.
    if (method === "POST" && action === "unsync" && seg.length === 3) {
      const membership = await getMembership(db, personId, user.uid);
      if (!membership || membership.role !== "owner") return json({ error: "owner_only" }, 403);
      const now = nowMs();
      const ownerGuard = `EXISTS (SELECT 1 FROM members WHERE person_id = ? AND uid = ? AND role = 'owner')`;
      const liveGuard = `${ownerGuard} AND EXISTS (SELECT 1 FROM persons WHERE id = ? AND deleted_at IS NULL)`;
      await db.batch([
        stmt(db, `UPDATE users SET synced_person_count = synced_person_count - 1, updated_at = ?
           WHERE synced_person_count > 0 AND uid IN (SELECT uid FROM members WHERE person_id = ?) AND ${liveGuard}`,
           now, personId, personId, user.uid, personId),
        stmt(db, `DELETE FROM entries WHERE person_id = ? AND ${ownerGuard}`,
           personId, personId, user.uid),
        stmt(db, `DELETE FROM entry_revisions WHERE person_id = ? AND ${ownerGuard}`,
           personId, personId, user.uid),
        stmt(db, `DELETE FROM members WHERE person_id = ? AND ${ownerGuard}`,
           personId, personId, user.uid),
        stmt(db, `DELETE FROM persons WHERE id = ? AND owner_uid = ?`,
           personId, user.uid),
      ]);
      const q = await getQuota(db, user.uid);
      return json({ unsynced: personId, quota: { syncedPersonCount: q.count, effectiveLimit: q.limit, overLimit: q.over } });
    }
  }

  return json({ error: "not_found" }, 404);
}

export default {
  async fetch(req: Request, env: Env, ctx: ExecutionContext): Promise<Response> {
    try {
      return await handle(req, env, ctx);
    } catch (e) {
      console.error("brodue-sync error", e);
      return json({ error: "internal" }, 500);
    }
  },
};
