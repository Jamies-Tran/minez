CREATE TABLE resource_scopes (
    resource_scope_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    resource_uuid CHAR(36) NOT NULL,
    scope_uuid CHAR(36) NOT NULL,
    created_by VARCHAR(526) DEFAULT NULL,
    created_at DATETIME DEFAULT NULL,
    updated_by VARCHAR(526) DEFAULT NULL,
    updated_at DATETIME DEFAULT NULL,
    CONSTRAINT fk_rs_resource_uuid FOREIGN KEY (resource_uuid) REFERENCES resources(resource_uuid),
    CONSTRAINT fk_rs_scope_uuid FOREIGN KEY (scope_uuid) REFERENCES scopes(scope_uuid)
);

CREATE UNIQUE INDEX idx_rs_resource_uuid_scope_uuid ON resource_scopes(resource_uuid, scope_uuid);