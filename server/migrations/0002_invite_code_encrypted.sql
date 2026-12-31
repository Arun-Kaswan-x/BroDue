-- Invite codes are stored encrypted (AES-GCM, key held only by the Worker
-- secret INVITE_CODE_ENCRYPTION_KEY) so the owner/managers can always view
-- the active code. The SHA-256 hash remains the lookup/uniqueness key.
ALTER TABLE persons ADD COLUMN invite_code_encrypted TEXT;
