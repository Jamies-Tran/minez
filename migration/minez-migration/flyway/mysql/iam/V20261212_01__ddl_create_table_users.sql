CREATE TABLE roles (
   role_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    role_uuid CHAR(36) UNIQUE NOT NULL,
    role_code VARCHAR(100) UNIQUE NOT NULL,
    role_name VARCHAR(256) NOT NULL,
    is_enabled BOOL DEFAULT TRUE,
    search VARCHAR(4000) NOT NULL,
    created_by VARCHAR(526) DEFAULT NULL,
    created_at DATETIME DEFAULT NULL,
    updated_by VARCHAR(526) DEFAULT NULL,
    updated_at DATETIME DEFAULT NULL
);

CREATE INDEX idx_r_role_uuid ON roles(role_uuid);