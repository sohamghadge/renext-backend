-- V3__Module2_Module3_Schema.sql
-- ReNEXT Module 2 (Entity Management) + Module 3 (Function Management) Schema

-- Enable UUID extension if not already enabled
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

-- =============================================
-- RE RECORDS (Entity 1 - Static)
-- =============================================
CREATE TABLE IF NOT EXISTS re_records (
    id                          UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    property_type               VARCHAR(100) NOT NULL,
    unique_property_identifier  VARCHAR(100) NOT NULL,
    address                     TEXT NOT NULL,
    latitude                    DECIMAL(10,7),
    longitude                   DECIMAL(10,7),
    area_size                   DECIMAL(12,2),
    area_unit                   VARCHAR(20) DEFAULT 'sqft',
    village                     VARCHAR(100),
    mandal                      VARCHAR(100),
    district                    VARCHAR(100),
    state                       VARCHAR(100),
    surveyor_user_id            UUID REFERENCES users(id) ON DELETE SET NULL,
    surveyor_remarks            TEXT,
    surveyor_document_path      TEXT,
    is_active                   BOOLEAN NOT NULL DEFAULT TRUE,
    approval_status             VARCHAR(30) NOT NULL DEFAULT 'DRAFT',
    created_by_user_id          UUID REFERENCES users(id) ON DELETE SET NULL,
    created_at                  TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
    updated_at                  TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
    CONSTRAINT uq_re_records_upi UNIQUE (unique_property_identifier)
);

CREATE INDEX IF NOT EXISTS idx_re_records_district ON re_records(district);
CREATE INDEX IF NOT EXISTS idx_re_records_mandal ON re_records(mandal);
CREATE INDEX IF NOT EXISTS idx_re_records_is_active ON re_records(is_active);
CREATE INDEX IF NOT EXISTS idx_re_records_created_by ON re_records(created_by_user_id);
CREATE INDEX IF NOT EXISTS idx_re_records_approval_status ON re_records(approval_status);

CREATE TRIGGER update_re_records_updated_at
    BEFORE UPDATE ON re_records
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

-- =============================================
-- OWNERSHIP RECORDS (Entity 2 - Dynamic)
-- =============================================
CREATE TABLE IF NOT EXISTS ownership_records (
    id                      UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    re_record_id            UUID NOT NULL REFERENCES re_records(id) ON DELETE CASCADE,
    owner_user_id           UUID REFERENCES users(id) ON DELETE SET NULL,
    owner_name              VARCHAR(255) NOT NULL,
    owner_type              VARCHAR(20) NOT NULL CHECK (owner_type IN ('INDIVIDUAL','CORPORATE')),
    ownership_issuance_date DATE,
    owner_status            VARCHAR(30) NOT NULL DEFAULT 'ACTIVE' CHECK (owner_status IN ('ACTIVE','ENCUMBERED')),
    is_current              BOOLEAN NOT NULL DEFAULT TRUE,
    created_at              TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
    updated_at              TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW()
);

CREATE INDEX IF NOT EXISTS idx_ownership_records_re_record ON ownership_records(re_record_id);
CREATE INDEX IF NOT EXISTS idx_ownership_records_owner_user ON ownership_records(owner_user_id);
CREATE INDEX IF NOT EXISTS idx_ownership_records_is_current ON ownership_records(is_current);

CREATE TRIGGER update_ownership_records_updated_at
    BEFORE UPDATE ON ownership_records
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

-- =============================================
-- PRICING RECORDS (Entities 6, 7, 8 - Dynamic)
-- Created BEFORE transaction tables due to FK constraints
-- =============================================
CREATE TABLE IF NOT EXISTS sale_pricing_records (
    id              UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    re_record_id    UUID REFERENCES re_records(id) ON DELETE SET NULL,
    amount          DECIMAL(18,2) NOT NULL,
    recorded_at     TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
    created_at      TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW()
);
CREATE INDEX IF NOT EXISTS idx_sale_pricing_re_record ON sale_pricing_records(re_record_id);

CREATE TABLE IF NOT EXISTS rental_pricing_records (
    id              UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    re_record_id    UUID REFERENCES re_records(id) ON DELETE SET NULL,
    amount          DECIMAL(18,2) NOT NULL,
    period_unit     VARCHAR(20) DEFAULT 'MONTH',
    recorded_at     TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
    created_at      TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW()
);
CREATE INDEX IF NOT EXISTS idx_rental_pricing_re_record ON rental_pricing_records(re_record_id);

CREATE TABLE IF NOT EXISTS brokerage_pricing_records (
    id              UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    re_record_id    UUID REFERENCES re_records(id) ON DELETE SET NULL,
    amount          DECIMAL(18,2) NOT NULL,
    recorded_at     TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
    created_at      TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW()
);
CREATE INDEX IF NOT EXISTS idx_brokerage_pricing_re_record ON brokerage_pricing_records(re_record_id);

-- =============================================
-- SALE TRANSACTION RECORDS (Entity 3 - Dynamic)
-- =============================================
CREATE TABLE IF NOT EXISTS sale_transaction_records (
    id                              UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    re_record_id                    UUID NOT NULL REFERENCES re_records(id),
    seller_name                     VARCHAR(255),
    seller_type                     VARCHAR(20) DEFAULT 'OWNER' CHECK (seller_type IN ('OWNER','PROXY')),
    seller_user_id                  UUID REFERENCES users(id) ON DELETE SET NULL,
    buyer_name                      VARCHAR(255),
    buyer_user_id                   UUID REFERENCES users(id) ON DELETE SET NULL,
    agent_name                      VARCHAR(255),
    agent_type                      VARCHAR(20) DEFAULT 'INDIVIDUAL' CHECK (agent_type IN ('INDIVIDUAL','CORPORATE')),
    agent_user_id                   UUID REFERENCES users(id) ON DELETE SET NULL,
    sale_pricing_id                 UUID REFERENCES sale_pricing_records(id),
    brokerage_pricing_id            UUID REFERENCES brokerage_pricing_records(id),
    sale_timestamp                  TIMESTAMP WITH TIME ZONE,
    sale_price_fixed_timestamp      TIMESTAMP WITH TIME ZONE,
    sale_price_reference            TEXT,
    brokerage_price_fixed_timestamp TIMESTAMP WITH TIME ZONE,
    brokerage_price_reference       TEXT,
    contract_document_path          TEXT,
    agent_digital_signature         TEXT,
    escrow_references               TEXT,
    money_flow_audit_trail          TEXT,
    approval_status                 VARCHAR(30) NOT NULL DEFAULT 'DRAFT',
    created_by_user_id              UUID REFERENCES users(id) ON DELETE SET NULL,
    created_at                      TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
    updated_at                      TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW()
);

CREATE INDEX IF NOT EXISTS idx_sale_txn_re_record ON sale_transaction_records(re_record_id);
CREATE INDEX IF NOT EXISTS idx_sale_txn_seller ON sale_transaction_records(seller_user_id);
CREATE INDEX IF NOT EXISTS idx_sale_txn_buyer ON sale_transaction_records(buyer_user_id);
CREATE INDEX IF NOT EXISTS idx_sale_txn_agent ON sale_transaction_records(agent_user_id);
CREATE INDEX IF NOT EXISTS idx_sale_txn_status ON sale_transaction_records(approval_status);

CREATE TRIGGER update_sale_transaction_records_updated_at
    BEFORE UPDATE ON sale_transaction_records
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

-- =============================================
-- RENTAL TRANSACTION RECORDS (Entity 4 - Dynamic)
-- =============================================
CREATE TABLE IF NOT EXISTS rental_transaction_records (
    id                               UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    re_record_id                     UUID NOT NULL REFERENCES re_records(id),
    leaser_name                      VARCHAR(255),
    leaser_type                      VARCHAR(20) DEFAULT 'OWNER' CHECK (leaser_type IN ('OWNER','PROXY')),
    leaser_user_id                   UUID REFERENCES users(id) ON DELETE SET NULL,
    tenant_name                      VARCHAR(255),
    tenant_user_id                   UUID REFERENCES users(id) ON DELETE SET NULL,
    agent_name                       VARCHAR(255),
    agent_type                       VARCHAR(20) DEFAULT 'INDIVIDUAL' CHECK (agent_type IN ('INDIVIDUAL','CORPORATE')),
    agent_user_id                    UUID REFERENCES users(id) ON DELETE SET NULL,
    rental_pricing_id                UUID REFERENCES rental_pricing_records(id),
    brokerage_pricing_id             UUID REFERENCES brokerage_pricing_records(id),
    rental_timestamp                 TIMESTAMP WITH TIME ZONE,
    rental_price_fixed_timestamp     TIMESTAMP WITH TIME ZONE,
    rental_price_reference           TEXT,
    brokerage_price_fixed_timestamp  TIMESTAMP WITH TIME ZONE,
    brokerage_price_reference        TEXT,
    contract_document_path           TEXT,
    agent_digital_signature          TEXT,
    escrow_references                TEXT,
    money_flow_audit_trail           TEXT,
    approval_status                  VARCHAR(30) NOT NULL DEFAULT 'DRAFT',
    created_by_user_id               UUID REFERENCES users(id) ON DELETE SET NULL,
    created_at                       TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
    updated_at                       TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW()
);

CREATE INDEX IF NOT EXISTS idx_rental_txn_re_record ON rental_transaction_records(re_record_id);
CREATE INDEX IF NOT EXISTS idx_rental_txn_leaser ON rental_transaction_records(leaser_user_id);
CREATE INDEX IF NOT EXISTS idx_rental_txn_tenant ON rental_transaction_records(tenant_user_id);
CREATE INDEX IF NOT EXISTS idx_rental_txn_agent ON rental_transaction_records(agent_user_id);
CREATE INDEX IF NOT EXISTS idx_rental_txn_status ON rental_transaction_records(approval_status);

CREATE TRIGGER update_rental_transaction_records_updated_at
    BEFORE UPDATE ON rental_transaction_records
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

-- =============================================
-- DISPUTE RECORDS (Entity 5 - Dynamic)
-- =============================================
CREATE TABLE IF NOT EXISTS dispute_records (
    id                      UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    re_record_id            UUID REFERENCES re_records(id) ON DELETE SET NULL,
    claimant_name           VARCHAR(255),
    claimant_type           VARCHAR(20) CHECK (claimant_type IN ('INDIVIDUAL','CORPORATE')),
    claimant_user_id        UUID REFERENCES users(id) ON DELETE SET NULL,
    respondent_name         VARCHAR(255),
    respondent_type         VARCHAR(20) CHECK (respondent_type IN ('INDIVIDUAL','CORPORATE')),
    respondent_user_id      UUID REFERENCES users(id) ON DELETE SET NULL,
    surveyor_user_id        UUID REFERENCES users(id) ON DELETE SET NULL,
    surveyor_remarks        TEXT,
    surveyor_document_path  TEXT,
    vro_digital_signature   TEXT,
    approval_status         VARCHAR(30) NOT NULL DEFAULT 'DRAFT',
    created_by_user_id      UUID REFERENCES users(id) ON DELETE SET NULL,
    created_at              TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
    updated_at              TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW()
);

CREATE INDEX IF NOT EXISTS idx_dispute_re_record ON dispute_records(re_record_id);
CREATE INDEX IF NOT EXISTS idx_dispute_claimant ON dispute_records(claimant_user_id);
CREATE INDEX IF NOT EXISTS idx_dispute_status ON dispute_records(approval_status);

CREATE TRIGGER update_dispute_records_updated_at
    BEFORE UPDATE ON dispute_records
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

-- =============================================
-- PROJECT RECORDS (Entity 9 - Dynamic)
-- =============================================
CREATE TABLE IF NOT EXISTS project_records (
    id                      UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    project_name            VARCHAR(255) NOT NULL,
    developer_name          VARCHAR(255) NOT NULL,
    developer_type          VARCHAR(20) NOT NULL CHECK (developer_type IN ('INDIVIDUAL','CORPORATE')),
    developer_user_id       UUID REFERENCES users(id) ON DELETE SET NULL,
    source_re_record_id     UUID REFERENCES re_records(id) ON DELETE SET NULL,
    outcome_re_record_id    UUID REFERENCES re_records(id) ON DELETE SET NULL,
    agent_name              VARCHAR(255),
    agent_user_id           UUID REFERENCES users(id) ON DELETE SET NULL,
    agent_digital_signature TEXT,
    approval_status         VARCHAR(30) NOT NULL DEFAULT 'DRAFT',
    created_by_user_id      UUID REFERENCES users(id) ON DELETE SET NULL,
    created_at              TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
    updated_at              TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW()
);

CREATE INDEX IF NOT EXISTS idx_project_developer ON project_records(developer_user_id);
CREATE INDEX IF NOT EXISTS idx_project_agent ON project_records(agent_user_id);
CREATE INDEX IF NOT EXISTS idx_project_status ON project_records(approval_status);

CREATE TRIGGER update_project_records_updated_at
    BEFORE UPDATE ON project_records
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

-- =============================================
-- APPROVAL WORKFLOW STEPS (Shared - all functions)
-- =============================================
CREATE TABLE IF NOT EXISTS approval_workflow_steps (
    id                  UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    entity_type         VARCHAR(50) NOT NULL,
    entity_id           UUID NOT NULL,
    function_type       VARCHAR(50) NOT NULL,
    step_number         INTEGER NOT NULL,
    required_role       VARCHAR(50) NOT NULL,
    required_user_id    UUID REFERENCES users(id) ON DELETE SET NULL,
    approver_user_id    UUID REFERENCES users(id) ON DELETE SET NULL,
    approver_name       VARCHAR(255),
    status              VARCHAR(30) NOT NULL DEFAULT 'PENDING' CHECK (status IN ('PENDING','APPROVED','REJECTED','SKIPPED')),
    digital_signature   VARCHAR(512),
    remarks             TEXT,
    signed_at           TIMESTAMP WITH TIME ZONE,
    created_at          TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
    CONSTRAINT uq_approval_step UNIQUE (entity_type, entity_id, step_number)
);

CREATE INDEX IF NOT EXISTS idx_approval_entity ON approval_workflow_steps(entity_type, entity_id);
CREATE INDEX IF NOT EXISTS idx_approval_required_user ON approval_workflow_steps(required_user_id, status);
CREATE INDEX IF NOT EXISTS idx_approval_required_role ON approval_workflow_steps(required_role, status);

-- =============================================
-- ENTITY AUDIT LOG (Zero Trust evidence)
-- =============================================
CREATE TABLE IF NOT EXISTS entity_audit_log (
    id              UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    entity_type     VARCHAR(50) NOT NULL,
    entity_id       UUID NOT NULL,
    actor_user_id   UUID REFERENCES users(id) ON DELETE SET NULL,
    actor_username  VARCHAR(100),
    action          VARCHAR(100) NOT NULL,
    state_snapshot  TEXT,
    previous_hash   VARCHAR(64),
    current_hash    VARCHAR(64) NOT NULL,
    ip_address      VARCHAR(45),
    created_at      TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW()
);

CREATE INDEX IF NOT EXISTS idx_audit_entity ON entity_audit_log(entity_type, entity_id);
CREATE INDEX IF NOT EXISTS idx_audit_created_at ON entity_audit_log(created_at);
