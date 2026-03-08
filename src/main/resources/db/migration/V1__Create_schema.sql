-- V1__Create_schema.sql
-- ReNEXT Database Schema

-- Enable UUID extension
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

-- Users Table
-- Enums are stored as VARCHAR to be compatible with JPA @Enumerated(EnumType.STRING)
CREATE TABLE users (
    id                       UUID         PRIMARY KEY DEFAULT uuid_generate_v4(),
    name                     VARCHAR(255) NOT NULL,
    contact_number           VARCHAR(20)  NOT NULL,
    address                  TEXT         NOT NULL,
    email                    VARCHAR(255) NOT NULL,
    username                 VARCHAR(100) NOT NULL,
    password                 VARCHAR(255) NOT NULL,
    user_type                VARCHAR(50)  NOT NULL,
    primary_classification   VARCHAR(50)  NOT NULL,
    secondary_classification VARCHAR(100) NULL,
    is_active                BOOLEAN      NOT NULL DEFAULT TRUE,
    created_at               TIMESTAMP    NOT NULL DEFAULT NOW(),
    updated_at               TIMESTAMP    NOT NULL DEFAULT NOW(),

    CONSTRAINT uq_users_email    UNIQUE (email),
    CONSTRAINT uq_users_username UNIQUE (username),

    CONSTRAINT chk_user_type CHECK (user_type IN (
        'RENEXT_ADMIN', 'CCLA', 'SPECIAL_CHIEF_SECRETARY',
        'DISTRICT_COLLECTOR', 'ADDITIONAL_COLLECTOR', 'RDO',
        'TAHSILDAR', 'DEPUTY_TAHSILDAR', 'VRO', 'VILLAGE_SURVEYOR',
        'OWNER', 'PROXY', 'MANAGER', 'AGENT', 'TENANT',
        'REAL_ESTATE_DEVELOPER', 'REAL_ESTATE_ANALYST', 'REAL_ESTATE_INVESTOR'
    )),

    CONSTRAINT chk_primary_classification CHECK (primary_classification IN (
        'ADMIN', 'ADMINISTRATION', 'CITIZENS', 'COMMERCIAL'
    ))
);

-- Indexes on users
CREATE INDEX idx_users_username               ON users (username);
CREATE INDEX idx_users_email                  ON users (email);
CREATE INDEX idx_users_user_type              ON users (user_type);
CREATE INDEX idx_users_primary_classification ON users (primary_classification);
CREATE INDEX idx_users_is_active              ON users (is_active);

-- Session Logs Table
CREATE TABLE session_logs (
    id          UUID         PRIMARY KEY DEFAULT uuid_generate_v4(),
    user_id     UUID         NULL REFERENCES users (id) ON DELETE SET NULL,
    action      VARCHAR(255) NOT NULL,
    ip_address  VARCHAR(100) NULL,
    user_agent  VARCHAR(500) NULL,
    details     TEXT         NULL,
    timestamp   TIMESTAMP    NOT NULL DEFAULT NOW()
);

-- Indexes on session_logs
CREATE INDEX idx_session_logs_user_id   ON session_logs (user_id);
CREATE INDEX idx_session_logs_timestamp ON session_logs (timestamp);
CREATE INDEX idx_session_logs_action    ON session_logs (action);

-- Auto-update updated_at trigger
CREATE OR REPLACE FUNCTION update_updated_at_column()
RETURNS TRIGGER AS $$
BEGIN
    NEW.updated_at = NOW();
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_users_updated_at
    BEFORE UPDATE ON users
    FOR EACH ROW
    EXECUTE FUNCTION update_updated_at_column();
