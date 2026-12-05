CREATE TABLE permissions (
    permission_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    permission_uuid CHAR(36) UNIQUE NOT NULL,
    scope_uuid CHAR(36) NOT NULL,
    permission_code VARCHAR(100) UNIQUE NOT NULL,
    permission_name VARCHAR(256) NOT NULL,
    is_enabled BOOL DEFAULT TRUE,
    search VARCHAR(4000) NOT NULL,
    created_by VARCHAR(526) DEFAULT NULL,
    created_at DATETIME DEFAULT NULL,
    updated_by VARCHAR(526) DEFAULT NULL,
    updated_at DATETIME DEFAULT NULL,
    CONSTRAINT fk_p_scope_uuid FOREIGN KEY (scope_uuid) REFERENCES scopes(scope_uuid)
);

CREATE INDEX idx_p_permission_uuid ON permissions(permission_uuid);
CREATE INDEX idx_p_permission_code ON permissions(permission_code);