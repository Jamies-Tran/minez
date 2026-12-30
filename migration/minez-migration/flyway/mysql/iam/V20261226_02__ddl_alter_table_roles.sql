ALTER TABLE roles ADD COLUMN application_uuid CHAR(36) NOT NULL;

ALTER TABLE roles ADD CONSTRAINT FOREIGN KEY (application_uuid) REFERENCES applications(application_uuid);