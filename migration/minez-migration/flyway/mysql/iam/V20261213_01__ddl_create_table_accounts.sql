CREATE TABLE accounts (
   account_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_uuid CHAR(36) NOT NULL,
    account_uuid CHAR(36) UNIQUE NOT NULL,
    username VARCHAR(256) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL,
    is_enabled BOOL NOT NULL,
    search VARCHAR(4000) NOT NULL,
    created_by VARCHAR(526) DEFAULT NULL,
    created_at DATETIME DEFAULT NULL,
    updated_by VARCHAR(526) DEFAULT NULL,
    updated_at DATETIME DEFAULT NULL,
    CONSTRAINT fk_a_user_uuid FOREIGN KEY (user_uuid) REFERENCES users (user_uuid)
);

CREATE INDEX idx_a_account_uuid ON accounts(account_uuid);