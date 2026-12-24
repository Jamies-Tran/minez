CREATE TABLE users (
   user_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_uuid CHAR(36) UNIQUE NOT NULL,
    first_name VARCHAR(256) NOT NULL,
    last_name VARCHAR(256) NOT NULL,
    address VARCHAR(512) DEFAULT NULL,
    email VARCHAR(256) UNIQUE NOT NULL,
    phone VARCHAR(50) UNIQUE  NOT NULL,
    is_enabled BOOL NOT NULL,
    search VARCHAR(4000) NOT NULL,
    created_by VARCHAR(526) DEFAULT NULL,
    created_at DATETIME DEFAULT NULL,
    updated_by VARCHAR(526) DEFAULT NULL,
    updated_at DATETIME DEFAULT NULL
);

CREATE INDEX idx_u_user_uuid ON users(user_uuid);