CREATE TABLE accounts (
   account_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_uuid CHAR(36) UNIQUE NOT NULL,
    account_uuid CHAR(36) UNIQUE NOT NULL,
    username UNIQUE VARCHAR(256) NOT NULL,
    password VARCHAR(100) NOT NULL,
    is_enabled BOOL NOT NULL,
    search VARCHAR(4000) NOT NULL,
    created_by VARCHAR(526) DEFAULT NULL,
    created_at DATETIME DEFAULT NULL,
    updated_by VARCHAR(526) DEFAULT NULL,
    updated_at DATETIME DEFAULT NULL
);

CREATE INDEX idx_u_user_uuid ON users(user_uuid);