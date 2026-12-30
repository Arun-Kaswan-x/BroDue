-- Owner option: members see the owner's account name/photo instead of the
-- group name. Stored server-side so every member's device learns it via sync.
ALTER TABLE persons ADD COLUMN shared_as_me INTEGER NOT NULL DEFAULT 0;
