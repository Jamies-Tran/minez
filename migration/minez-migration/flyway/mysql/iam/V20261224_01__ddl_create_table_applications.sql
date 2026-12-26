CREATE TABLE applications (
   application_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    application_uuid CHAR(36) UNIQUE NOT NULL,
    application_name VARCHAR(100) UNIQUE  NOT NULL,
    avatar_url VARCHAR(256) DEFAULT NULL,
    base_url VARCHAR(256) UNIQUE NOT NULL,
    login_url VARCHAR(256) NOT NULL,
    logout_url VARCHAR(256) NOT NULL,
    description VARCHAR(4000) DEFAULT NULL,
    is_enabled BOOL DEFAULT TRUE,
    search VARCHAR(4000) NOT NULL,
    created_by VARCHAR(526) DEFAULT NULL,
    created_at DATETIME DEFAULT NULL,
    updated_by VARCHAR(526) DEFAULT NULL,
    updated_at DATETIME DEFAULT NULL
);

CREATE INDEX idx_a_application_uuid ON applications(application_uuid);