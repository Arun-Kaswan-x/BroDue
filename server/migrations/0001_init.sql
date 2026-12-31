-- BroDue sync schema v1: users, config, synced persons (ledgers), members,
-- entries, devices, entry revisions. One database per environment.

CREATE TABLE users (
    uid TEXT PRIMARY KEY,
    name TEXT,
    email TEXT,
    photo_url TEXT,
    -- NULL = use config.default_person_limit
    person_limit_override INTEGER CHECK (person_limit_override IS NULL OR person_limit_override > 0),
    -- Cached count of active memberships in non-deleted synced persons,
    -- maintained atomically with every membership change.
    synced_person_count INTEGER NOT NULL DEFAULT 0 CHECK (synced_person_count >= 0),
    -- Transient marker making quota-consuming inserts conditional in one batch.
    last_quota_op_id TEXT,
    created_at INTEGER NOT NULL,
    updated_at INTEGER NOT NULL
);

CREATE TABLE config (
    id INTEGER PRIMARY KEY CHECK (id = 1),
    default_person_limit INTEGER NOT NULL DEFAULT 25 CHECK (default_person_limit > 0)
);
INSERT INTO config (id, default_person_limit) VALUES (1, 25);

CREATE TABLE persons (
    id TEXT PRIMARY KEY,
    owner_uid TEXT NOT NULL,
    name TEXT NOT NULL,
    mobile TEXT NOT NULL DEFAULT '',
    currency TEXT NOT NULL DEFAULT '₹',
    archived INTEGER NOT NULL DEFAULT 0 CHECK (archived IN (0, 1)),
    -- Server-owned aggregates over live entries. Net balance is derived
    -- in reads as recv_total_minor - sent_total_minor (never stored).
    recv_total_minor INTEGER NOT NULL DEFAULT 0 CHECK (recv_total_minor >= 0),
    sent_total_minor INTEGER NOT NULL DEFAULT 0 CHECK (sent_total_minor >= 0),
    recv_count INTEGER NOT NULL DEFAULT 0 CHECK (recv_count >= 0),
    sent_count INTEGER NOT NULL DEFAULT 0 CHECK (sent_count >= 0),
    -- Monotonic per-person sync clock shared by the person row and its entries.
    version INTEGER NOT NULL DEFAULT 1 CHECK (version >= 1),
    -- Tombstone: NULL = alive. Rows are retained so other devices learn
    -- about the deletion through delta sync; purged later by a cron job.
    deleted_at INTEGER,
    -- Invite code: only the SHA-256 hash of the normalized 6-char code.
    invite_code_hash TEXT,
    invite_generated_by TEXT,
    invite_generated_at INTEGER,
    last_op_id TEXT,
    created_at INTEGER NOT NULL,
    updated_at INTEGER NOT NULL
);
CREATE UNIQUE INDEX persons_invite_hash_idx
    ON persons (invite_code_hash)
    WHERE invite_code_hash IS NOT NULL;

CREATE TABLE members (
    person_id TEXT NOT NULL REFERENCES persons (id),
    uid TEXT NOT NULL REFERENCES users (uid),
    role TEXT NOT NULL CHECK (role IN ('owner', 'member')),
    can_create INTEGER NOT NULL DEFAULT 0 CHECK (can_create IN (0, 1)),
    -- 0 = cannot edit/delete entries, 1 = own entries only, 2 = all entries
    edit_scope INTEGER NOT NULL DEFAULT 0 CHECK (edit_scope IN (0, 1, 2)),
    can_manage_members INTEGER NOT NULL DEFAULT 0 CHECK (can_manage_members IN (0, 1)),
    muted INTEGER NOT NULL DEFAULT 0 CHECK (muted IN (0, 1)),
    joined_at INTEGER NOT NULL,
    invited_by TEXT,
    PRIMARY KEY (person_id, uid)
);
-- "My groups" lookup by user, covering for role.
CREATE INDEX members_uid_idx ON members (uid, person_id, role);

CREATE TABLE entries (
    id TEXT PRIMARY KEY,
    person_id TEXT NOT NULL REFERENCES persons (id),
    -- 1 = Receive, 2 = Send (gave)
    type INTEGER NOT NULL CHECK (type IN (1, 2)),
    amount_minor INTEGER NOT NULL CHECK (amount_minor > 0),
    note TEXT NOT NULL DEFAULT '',
    timefilled INTEGER NOT NULL DEFAULT 0,
    timereal INTEGER NOT NULL DEFAULT 0,
    category TEXT NOT NULL DEFAULT '',
    category_icon TEXT NOT NULL DEFAULT '',
    created_by TEXT NOT NULL,
    updated_by TEXT NOT NULL,
    version INTEGER NOT NULL CHECK (version >= 1),
    deleted_at INTEGER,
    last_op_id TEXT,
    created_at INTEGER NOT NULL,
    updated_at INTEGER NOT NULL
);
-- Delta pull for one person: entries with version > cursor, in order.
CREATE INDEX entries_person_version_idx ON entries (person_id, version, id);

CREATE TABLE devices (
    token TEXT PRIMARY KEY,
    uid TEXT NOT NULL REFERENCES users (uid),
    updated_at INTEGER NOT NULL
);
CREATE INDEX devices_uid_idx ON devices (uid, token);

-- Snapshot of an entry before an edit/delete/resurrect, for shared-ledger
-- history. Written only on change (never on create) inside the same batch.
CREATE TABLE entry_revisions (
    id TEXT PRIMARY KEY,
    entry_id TEXT NOT NULL,
    person_id TEXT NOT NULL,
    actor_uid TEXT NOT NULL,
    action TEXT NOT NULL CHECK (action IN ('update', 'delete')),
    prev_type INTEGER,
    prev_amount_minor INTEGER,
    prev_note TEXT,
    prev_timefilled INTEGER,
    prev_timereal INTEGER,
    prev_category TEXT,
    prev_category_icon TEXT,
    prev_deleted_at INTEGER,
    created_at INTEGER NOT NULL
);
CREATE INDEX entry_revisions_entry_idx ON entry_revisions (entry_id, created_at);
