-- V2__Seed_admin_user.sql
-- Seed initial RENEXT_ADMIN user
-- Password plaintext: "Password"
-- BCrypt(12) hash of "Password":
--   $2a$12$RdsBVNQvBM9yKPDOT.s5QOKBMf3nKHxCPVLpDsPLiEDxQLNv9VQmK

INSERT INTO users (
    id,
    name,
    contact_number,
    address,
    email,
    username,
    password,
    user_type,
    primary_classification,
    secondary_classification,
    is_active,
    created_at,
    updated_at
) VALUES (
    uuid_generate_v4(),
    'Potharaju Hari Prasad',
    '8595108749',
    'Sample Address',
    'hari.prasad@genbanext.com',
    'hari',
    '$2a$12$RdsBVNQvBM9yKPDOT.s5QOKBMf3nKHxCPVLpDsPLiEDxQLNv9VQmK',
    'RENEXT_ADMIN',
    'ADMIN',
    NULL,
    TRUE,
    NOW(),
    NOW()
);
