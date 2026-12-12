CREATE TABLE role_scopes (
   role_scope_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    role_uuid CHAR(36) NOT NULL,
    scope_uuid CHAR(36) NOT NULL ,
    created_by VARCHAR(526) DEFAULT NULL,
    created_at DATETIME DEFAULT NULL,
    updated_by VARCHAR(526) DEFAULT NULL,
    updated_at DATETIME DEFAULT NULL,
    CONSTRAINT fk_ros_role_uuid FOREIGN KEY (role_uuid) REFERENCES roles(role_uuid),
    CONSTRAINT fk_ros_scope_uuid FOREIGN KEY (scope_uuid) REFERENCES scopes(scope_uuid)
);

CREATE UNIQUE INDEX idx_ros_role_uuid_scope_uuid ON role_scopes(role_uuid, scope_uuid);