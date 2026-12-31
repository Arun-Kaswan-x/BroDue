-- Owner unsync deletes a person's revisions by person_id; without this
-- index that delete scans the whole entry_revisions table.
CREATE INDEX entry_revisions_person_idx
    ON entry_revisions (person_id, created_at);
