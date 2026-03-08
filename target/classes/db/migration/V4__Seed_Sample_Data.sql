-- V4__Seed_Sample_Data.sql
-- Sample data for ReNEXT Module 2 & 3 - Jubilee Hills, Hyderabad
-- All seed user passwords: "Password" (BCrypt hash from V2)

DO $$
DECLARE
    admin_id              UUID;

    -- Seed user IDs (hardcoded for deterministic FK references)
    vro_id                UUID := 'a1000000-0000-0000-0000-000000000001';
    tahsildar_id          UUID := 'a1000000-0000-0000-0000-000000000002';
    rdo_id                UUID := 'a1000000-0000-0000-0000-000000000003';
    addl_collector_id     UUID := 'a1000000-0000-0000-0000-000000000004';
    dist_collector_id     UUID := 'a1000000-0000-0000-0000-000000000005';
    scs_id                UUID := 'a1000000-0000-0000-0000-000000000006';
    ccla_id               UUID := 'a1000000-0000-0000-0000-000000000007';
    owner1_id             UUID := 'a1000000-0000-0000-0000-000000000008';
    owner2_id             UUID := 'a1000000-0000-0000-0000-000000000009';
    owner3_id             UUID := 'a1000000-0000-0000-0000-000000000010';
    agent1_id             UUID := 'a1000000-0000-0000-0000-000000000011';
    agent2_id             UUID := 'a1000000-0000-0000-0000-000000000012';
    tenant1_id            UUID := 'a1000000-0000-0000-0000-000000000013';
    tenant2_id            UUID := 'a1000000-0000-0000-0000-000000000014';
    developer_id          UUID := 'a1000000-0000-0000-0000-000000000015';
    analyst_id            UUID := 'a1000000-0000-0000-0000-000000000016';
    investor_id           UUID := 'a1000000-0000-0000-0000-000000000017';
    surveyor_id           UUID := 'a1000000-0000-0000-0000-000000000018';

    -- RE Record IDs
    re1_id  UUID := 'b1000000-0000-0000-0000-000000000001';
    re2_id  UUID := 'b1000000-0000-0000-0000-000000000002';
    re3_id  UUID := 'b1000000-0000-0000-0000-000000000003';
    re4_id  UUID := 'b1000000-0000-0000-0000-000000000004';
    re5_id  UUID := 'b1000000-0000-0000-0000-000000000005';
    re6_id  UUID := 'b1000000-0000-0000-0000-000000000006';
    re7_id  UUID := 'b1000000-0000-0000-0000-000000000007';
    re8_id  UUID := 'b1000000-0000-0000-0000-000000000008';

    -- Ownership Record IDs
    ow1_id  UUID := 'c1000000-0000-0000-0000-000000000001';
    ow2_id  UUID := 'c1000000-0000-0000-0000-000000000002';
    ow3_id  UUID := 'c1000000-0000-0000-0000-000000000003';
    ow4_id  UUID := 'c1000000-0000-0000-0000-000000000004';
    ow5_id  UUID := 'c1000000-0000-0000-0000-000000000005';
    ow6_id  UUID := 'c1000000-0000-0000-0000-000000000006';
    ow7_id  UUID := 'c1000000-0000-0000-0000-000000000007';
    ow8_id  UUID := 'c1000000-0000-0000-0000-000000000008';

    -- Sale pricing IDs
    sp1_id  UUID := 'd1000000-0000-0000-0000-000000000001';
    sp2_id  UUID := 'd1000000-0000-0000-0000-000000000002';
    sp3_id  UUID := 'd1000000-0000-0000-0000-000000000003';

    -- Rental pricing IDs
    rp1_id  UUID := 'd2000000-0000-0000-0000-000000000001';
    rp2_id  UUID := 'd2000000-0000-0000-0000-000000000002';
    rp3_id  UUID := 'd2000000-0000-0000-0000-000000000003';

    -- Brokerage pricing IDs
    bp1_id  UUID := 'd3000000-0000-0000-0000-000000000001';
    bp2_id  UUID := 'd3000000-0000-0000-0000-000000000002';
    bp3_id  UUID := 'd3000000-0000-0000-0000-000000000003';
    bp4_id  UUID := 'd3000000-0000-0000-0000-000000000004';
    bp5_id  UUID := 'd3000000-0000-0000-0000-000000000005';
    bp6_id  UUID := 'd3000000-0000-0000-0000-000000000006';

    -- Sale transaction IDs
    st1_id  UUID := 'e1000000-0000-0000-0000-000000000001';
    st2_id  UUID := 'e1000000-0000-0000-0000-000000000002';
    st3_id  UUID := 'e1000000-0000-0000-0000-000000000003';

    -- Rental transaction IDs
    rt1_id  UUID := 'e2000000-0000-0000-0000-000000000001';
    rt2_id  UUID := 'e2000000-0000-0000-0000-000000000002';
    rt3_id  UUID := 'e2000000-0000-0000-0000-000000000003';

    -- Dispute record IDs
    dr1_id  UUID := 'f1000000-0000-0000-0000-000000000001';
    dr2_id  UUID := 'f1000000-0000-0000-0000-000000000002';

    -- Project record ID
    pr1_id  UUID := 'f2000000-0000-0000-0000-000000000001';

BEGIN
    -- Retrieve admin user id
    SELECT id INTO admin_id FROM users WHERE username = 'hari';

    -- =============================================
    -- SEED USERS
    -- =============================================
    INSERT INTO users (id, name, contact_number, address, email, username, password,
                       user_type, primary_classification, secondary_classification,
                       is_active, created_at, updated_at)
    VALUES
    (vro_id,
     'Ramesh Kumar Verma', '9876543201', 'Khairtabad Village, Hyderabad - 500004',
     'vro.khairtabad@renext.in', 'vro.khairtabad',
     '$2a$12$RdsBVNQvBM9yKPDOT.s5QOKBMf3nKHxCPVLpDsPLiEDxQLNv9VQmK',
     'VRO', 'ADMINISTRATION', 'Village', TRUE, NOW(), NOW()),

    (surveyor_id,
     'Suresh Babu Nair', '9876543202', 'Khairtabad Village, Hyderabad - 500004',
     'surveyor.khairtabad@renext.in', 'surveyor.khairtabad',
     '$2a$12$RdsBVNQvBM9yKPDOT.s5QOKBMf3nKHxCPVLpDsPLiEDxQLNv9VQmK',
     'VILLAGE_SURVEYOR', 'ADMINISTRATION', 'Village', TRUE, NOW(), NOW()),

    (tahsildar_id,
     'Priya Sharma Reddy', '9876543203', 'Khairtabad Mandal Office, Hyderabad - 500004',
     'tahsildar.khairtabad@renext.in', 'tahsildar.khairtabad',
     '$2a$12$RdsBVNQvBM9yKPDOT.s5QOKBMf3nKHxCPVLpDsPLiEDxQLNv9VQmK',
     'TAHSILDAR', 'ADMINISTRATION', 'Mandal', TRUE, NOW(), NOW()),

    (rdo_id,
     'Venkata Rao Chaturvedi', '9876543204', 'Revenue Division Office, Hyderabad North - 500080',
     'rdo.hyderabad@renext.in', 'rdo.hyderabad',
     '$2a$12$RdsBVNQvBM9yKPDOT.s5QOKBMf3nKHxCPVLpDsPLiEDxQLNv9VQmK',
     'RDO', 'ADMINISTRATION', 'Revenue Division', TRUE, NOW(), NOW()),

    (addl_collector_id,
     'Anjali Mehta Singh', '9876543205', 'Collectorate, Hyderabad - 500063',
     'addl.collector.hyderabad@renext.in', 'addl.collector.hyd',
     '$2a$12$RdsBVNQvBM9yKPDOT.s5QOKBMf3nKHxCPVLpDsPLiEDxQLNv9VQmK',
     'ADDITIONAL_COLLECTOR', 'ADMINISTRATION', 'District', TRUE, NOW(), NOW()),

    (dist_collector_id,
     'Srinivas Rao Pillai', '9876543206', 'District Collectorate, Hyderabad - 500063',
     'collector.hyderabad@renext.in', 'collector.hyderabad',
     '$2a$12$RdsBVNQvBM9yKPDOT.s5QOKBMf3nKHxCPVLpDsPLiEDxQLNv9VQmK',
     'DISTRICT_COLLECTOR', 'ADMINISTRATION', 'District', TRUE, NOW(), NOW()),

    (scs_id,
     'Kiran Kumar Naidu', '9876543207', 'Secretariat, Hyderabad - 500022',
     'scs.telangana@renext.in', 'scs.telangana',
     '$2a$12$RdsBVNQvBM9yKPDOT.s5QOKBMf3nKHxCPVLpDsPLiEDxQLNv9VQmK',
     'SPECIAL_CHIEF_SECRETARY', 'ADMINISTRATION', 'State', TRUE, NOW(), NOW()),

    (ccla_id,
     'Padma Laxmi Rao', '9876543208', 'CCLA Office, Hyderabad - 500022',
     'ccla.telangana@renext.in', 'ccla.telangana',
     '$2a$12$RdsBVNQvBM9yKPDOT.s5QOKBMf3nKHxCPVLpDsPLiEDxQLNv9VQmK',
     'CCLA', 'ADMINISTRATION', 'State', TRUE, NOW(), NOW()),

    (owner1_id,
     'Arjun Kapoor Malhotra', '9876543209', 'H.No 8-2-293, Road No.12, Jubilee Hills, Hyderabad - 500033',
     'arjun.kapoor@gmail.com', 'arjun.kapoor',
     '$2a$12$RdsBVNQvBM9yKPDOT.s5QOKBMf3nKHxCPVLpDsPLiEDxQLNv9VQmK',
     'OWNER', 'CITIZENS', NULL, TRUE, NOW(), NOW()),

    (owner2_id,
     'Deepika Reddy Nambiar', '9876543210', 'Flat 301, Symphony Towers, Jubilee Hills, Hyderabad - 500033',
     'deepika.reddy@gmail.com', 'deepika.reddy',
     '$2a$12$RdsBVNQvBM9yKPDOT.s5QOKBMf3nKHxCPVLpDsPLiEDxQLNv9VQmK',
     'OWNER', 'CITIZENS', NULL, TRUE, NOW(), NOW()),

    (owner3_id,
     'Sunil Verma Agarwal', '9876543211', 'Villa 5, Green Woods, Road No.36, Jubilee Hills, Hyderabad - 500033',
     'sunil.verma@yahoo.com', 'sunil.verma',
     '$2a$12$RdsBVNQvBM9yKPDOT.s5QOKBMf3nKHxCPVLpDsPLiEDxQLNv9VQmK',
     'OWNER', 'CITIZENS', NULL, TRUE, NOW(), NOW()),

    (agent1_id,
     'Ravi Shankar Properties', '9876543212', '2nd Floor, Hitech City Road, Madhapur, Hyderabad - 500081',
     'ravi.shankar@rsprop.com', 'ravi.shankar.agent',
     '$2a$12$RdsBVNQvBM9yKPDOT.s5QOKBMf3nKHxCPVLpDsPLiEDxQLNv9VQmK',
     'AGENT', 'COMMERCIAL', NULL, TRUE, NOW(), NOW()),

    (agent2_id,
     'Meena Iyer Realtors', '9876543213', 'Shop 12, Jubilee Hills Check Post, Hyderabad - 500033',
     'meena.iyer@mireal.com', 'meena.iyer.agent',
     '$2a$12$RdsBVNQvBM9yKPDOT.s5QOKBMf3nKHxCPVLpDsPLiEDxQLNv9VQmK',
     'AGENT', 'COMMERCIAL', NULL, TRUE, NOW(), NOW()),

    (tenant1_id,
     'Ashok Kumar Joshi', '9876543214', 'Old Address, Banjara Hills, Hyderabad - 500034',
     'ashok.joshi@techcorp.in', 'ashok.joshi.tenant',
     '$2a$12$RdsBVNQvBM9yKPDOT.s5QOKBMf3nKHxCPVLpDsPLiEDxQLNv9VQmK',
     'TENANT', 'COMMERCIAL', NULL, TRUE, NOW(), NOW()),

    (tenant2_id,
     'Kavitha Srinivasan Pillai', '9876543215', 'Old Address, Madhapur, Hyderabad - 500081',
     'kavitha.srinivasan@startup.io', 'kavitha.srinivasan.tenant',
     '$2a$12$RdsBVNQvBM9yKPDOT.s5QOKBMf3nKHxCPVLpDsPLiEDxQLNv9VQmK',
     'TENANT', 'COMMERCIAL', NULL, TRUE, NOW(), NOW()),

    (developer_id,
     'Prestige Constructions Pvt Ltd', '9876543216', '3rd Floor, Prestige Towers, Somajiguda, Hyderabad - 500082',
     'contact@prestigeconstructions.in', 'prestige.developer',
     '$2a$12$RdsBVNQvBM9yKPDOT.s5QOKBMf3nKHxCPVLpDsPLiEDxQLNv9VQmK',
     'REAL_ESTATE_DEVELOPER', 'COMMERCIAL', NULL, TRUE, NOW(), NOW()),

    (analyst_id,
     'Lakshmi Prasanna Kothari', '9876543217', 'Analyst Hub, Banjara Hills, Hyderabad - 500034',
     'lakshmi.kothari@reanalytics.in', 'lakshmi.kothari.analyst',
     '$2a$12$RdsBVNQvBM9yKPDOT.s5QOKBMf3nKHxCPVLpDsPLiEDxQLNv9VQmK',
     'REAL_ESTATE_ANALYST', 'COMMERCIAL', NULL, TRUE, NOW(), NOW()),

    (investor_id,
     'Rajesh Gupta Investments', '9876543218', 'Investment House, HITEC City, Hyderabad - 500081',
     'rajesh.gupta@rgfinance.in', 'rajesh.gupta.investor',
     '$2a$12$RdsBVNQvBM9yKPDOT.s5QOKBMf3nKHxCPVLpDsPLiEDxQLNv9VQmK',
     'REAL_ESTATE_INVESTOR', 'COMMERCIAL', NULL, TRUE, NOW(), NOW())
    ON CONFLICT (username) DO NOTHING;

    -- =============================================
    -- RE RECORDS (8 properties in Jubilee Hills)
    -- =============================================
    INSERT INTO re_records (id, property_type, unique_property_identifier, address,
                             latitude, longitude, area_size, area_unit,
                             village, mandal, district, state,
                             surveyor_user_id, surveyor_remarks, is_active, approval_status,
                             created_by_user_id, created_at, updated_at)
    VALUES
    (re1_id, 'Villa',
     'JH-PLOT-001', '8-2-293/A, Road No. 12, Jubilee Hills, Hyderabad',
     17.4215000, 78.4085000, 450.00, 'sqyd',
     'Khairtabad', 'Khairtabad', 'Hyderabad', 'Telangana',
     surveyor_id, 'Land records verified by village surveyor. All boundaries confirmed.',
     TRUE, 'APPROVED', vro_id, NOW(), NOW()),

    (re2_id, 'Flat',
     'JH-FLAT-002', 'Flat 301, Symphony Towers, Road No. 45, Jubilee Hills, Hyderabad',
     17.4239000, 78.4738000, 1850.00, 'sqft',
     'Khairtabad', 'Khairtabad', 'Hyderabad', 'Telangana',
     surveyor_id, 'Apartment unit verified. GHMC approved plan on record.',
     TRUE, 'APPROVED', vro_id, NOW(), NOW()),

    (re3_id, 'Commercial Building',
     'JH-COMM-003', '3rd Floor, Jubilee Hills Check Post Commercial Complex, Hyderabad',
     17.4280000, 78.4650000, 3200.00, 'sqft',
     'Khairtabad', 'Khairtabad', 'Hyderabad', 'Telangana',
     surveyor_id, 'Commercial property. Lease deed and occupancy certificate verified.',
     TRUE, 'APPROVED', vro_id, NOW(), NOW()),

    (re4_id, 'Plot',
     'JH-PLOT-004', 'Plot No. 124, Road No. 36, Jubilee Hills, Hyderabad',
     17.4200000, 78.4050000, 300.00, 'sqyd',
     'Khairtabad', 'Khairtabad', 'Hyderabad', 'Telangana',
     surveyor_id, 'Open plot. Survey stones in place. FMB sketch attached.',
     TRUE, 'IN_REVIEW', vro_id, NOW(), NOW()),

    (re5_id, 'Row House',
     'JH-ROW-005', 'Row House 7, Green Woods, Road No. 36, Jubilee Hills, Hyderabad',
     17.4260000, 78.4720000, 2400.00, 'sqft',
     'Khairtabad', 'Khairtabad', 'Hyderabad', 'Telangana',
     surveyor_id, 'Row house verified. Approved layout plan attached.',
     TRUE, 'APPROVED', vro_id, NOW(), NOW()),

    (re6_id, 'Agricultural Land',
     'JH-AGRI-006', 'Survey No. 234, Jubilee Hills Extension, Hyderabad',
     17.4190000, 78.4030000, 2.00, 'acres',
     'Khairtabad', 'Khairtabad', 'Hyderabad', 'Telangana',
     surveyor_id, 'Agricultural land. Patta document and FMB verified.',
     TRUE, 'DRAFT', vro_id, NOW(), NOW()),

    (re7_id, 'Office Space',
     'JH-OFFC-007', 'Unit 501, Jubilee Business Park, Road No. 44, Jubilee Hills, Hyderabad',
     17.4310000, 78.4760000, 2800.00, 'sqft',
     'Khairtabad', 'Khairtabad', 'Hyderabad', 'Telangana',
     surveyor_id, 'Office unit verified. Occupancy certificate available.',
     TRUE, 'APPROVED', vro_id, NOW(), NOW()),

    (re8_id, 'Penthouse',
     'JH-PENT-008', 'Penthouse, Skyline Residency, Road No. 10, Jubilee Hills, Hyderabad',
     17.4250000, 78.4700000, 4500.00, 'sqft',
     'Khairtabad', 'Khairtabad', 'Hyderabad', 'Telangana',
     surveyor_id, 'Penthouse unit verified. Registered sale deed on record.',
     TRUE, 'APPROVED', vro_id, NOW(), NOW())
    ON CONFLICT (unique_property_identifier) DO NOTHING;

    -- =============================================
    -- OWNERSHIP RECORDS
    -- =============================================
    INSERT INTO ownership_records (id, re_record_id, owner_user_id, owner_name, owner_type,
                                   ownership_issuance_date, owner_status, is_current,
                                   created_at, updated_at)
    VALUES
    (ow1_id, re1_id, owner1_id, 'Arjun Kapoor Malhotra', 'INDIVIDUAL',
     '2018-04-15', 'ACTIVE', TRUE, NOW(), NOW()),

    (ow2_id, re2_id, owner2_id, 'Deepika Reddy Nambiar', 'INDIVIDUAL',
     '2019-08-20', 'ACTIVE', TRUE, NOW(), NOW()),

    (ow3_id, re3_id, NULL, 'JH Commercial Holdings Pvt Ltd', 'CORPORATE',
     '2015-01-10', 'ACTIVE', TRUE, NOW(), NOW()),

    (ow4_id, re4_id, owner3_id, 'Sunil Verma Agarwal', 'INDIVIDUAL',
     '2020-03-05', 'ENCUMBERED', TRUE, NOW(), NOW()),

    (ow5_id, re5_id, owner1_id, 'Arjun Kapoor Malhotra', 'INDIVIDUAL',
     '2017-11-25', 'ACTIVE', TRUE, NOW(), NOW()),

    (ow6_id, re6_id, owner2_id, 'Deepika Reddy Nambiar', 'INDIVIDUAL',
     '2016-06-30', 'ACTIVE', TRUE, NOW(), NOW()),

    (ow7_id, re7_id, NULL, 'Prestige Constructions Pvt Ltd', 'CORPORATE',
     '2021-09-14', 'ACTIVE', TRUE, NOW(), NOW()),

    (ow8_id, re8_id, owner3_id, 'Sunil Verma Agarwal', 'INDIVIDUAL',
     '2022-02-28', 'ACTIVE', TRUE, NOW(), NOW())
    ON CONFLICT DO NOTHING;

    -- =============================================
    -- PRICING RECORDS
    -- =============================================

    -- Sale Pricing
    INSERT INTO sale_pricing_records (id, re_record_id, amount, recorded_at, created_at)
    VALUES
    (sp1_id, re1_id, 18500000.00, NOW() - INTERVAL '30 days', NOW() - INTERVAL '30 days'),
    (sp2_id, re2_id, 9800000.00,  NOW() - INTERVAL '15 days', NOW() - INTERVAL '15 days'),
    (sp3_id, re5_id, 22000000.00, NOW() - INTERVAL '7 days',  NOW() - INTERVAL '7 days')
    ON CONFLICT DO NOTHING;

    -- Rental Pricing
    INSERT INTO rental_pricing_records (id, re_record_id, amount, period_unit, recorded_at, created_at)
    VALUES
    (rp1_id, re3_id, 150000.00, 'MONTH', NOW() - INTERVAL '20 days', NOW() - INTERVAL '20 days'),
    (rp2_id, re7_id, 85000.00,  'MONTH', NOW() - INTERVAL '10 days', NOW() - INTERVAL '10 days'),
    (rp3_id, re2_id, 45000.00,  'MONTH', NOW() - INTERVAL '5 days',  NOW() - INTERVAL '5 days')
    ON CONFLICT DO NOTHING;

    -- Brokerage Pricing
    INSERT INTO brokerage_pricing_records (id, re_record_id, amount, recorded_at, created_at)
    VALUES
    (bp1_id, re1_id, 370000.00, NOW() - INTERVAL '30 days', NOW() - INTERVAL '30 days'),
    (bp2_id, re2_id, 196000.00, NOW() - INTERVAL '15 days', NOW() - INTERVAL '15 days'),
    (bp3_id, re5_id, 440000.00, NOW() - INTERVAL '7 days',  NOW() - INTERVAL '7 days'),
    (bp4_id, re3_id, 300000.00, NOW() - INTERVAL '20 days', NOW() - INTERVAL '20 days'),
    (bp5_id, re7_id, 170000.00, NOW() - INTERVAL '10 days', NOW() - INTERVAL '10 days'),
    (bp6_id, re2_id, 90000.00,  NOW() - INTERVAL '5 days',  NOW() - INTERVAL '5 days')
    ON CONFLICT DO NOTHING;

    -- =============================================
    -- SALE TRANSACTION RECORDS (3 records)
    -- st1: fully approved, st2 & st3: in-progress
    -- =============================================
    INSERT INTO sale_transaction_records (
        id, re_record_id, seller_name, seller_type, seller_user_id,
        buyer_name, buyer_user_id,
        agent_name, agent_type, agent_user_id,
        sale_pricing_id, brokerage_pricing_id,
        sale_timestamp, sale_price_fixed_timestamp, sale_price_reference,
        brokerage_price_fixed_timestamp, brokerage_price_reference,
        escrow_references, money_flow_audit_trail,
        approval_status, created_by_user_id, created_at, updated_at)
    VALUES
    -- ST1: Fully approved sale of Villa re1
    (st1_id, re1_id,
     'Arjun Kapoor Malhotra', 'OWNER', owner1_id,
     'Rajesh Gupta Investments', investor_id,
     'Ravi Shankar Properties', 'INDIVIDUAL', agent1_id,
     sp1_id, bp1_id,
     NOW() - INTERVAL '25 days', NOW() - INTERVAL '28 days', 'REF-SALE-JH-001',
     NOW() - INTERVAL '28 days', 'REF-BROK-JH-001',
     'ESC-001-HDFC-2024', 'NEFT-TXN-001|NEFT-TXN-002|STAMP-DUTY-001',
     'APPROVED', agent1_id, NOW() - INTERVAL '30 days', NOW() - INTERVAL '25 days'),

    -- ST2: In-review sale of Flat re2
    (st2_id, re2_id,
     'Deepika Reddy Nambiar', 'OWNER', owner2_id,
     'Lakshmi Prasanna Kothari', analyst_id,
     'Meena Iyer Realtors', 'INDIVIDUAL', agent2_id,
     sp2_id, bp2_id,
     NULL, NOW() - INTERVAL '12 days', 'REF-SALE-JH-002',
     NOW() - INTERVAL '12 days', 'REF-BROK-JH-002',
     'ESC-002-ICICI-2024', NULL,
     'IN_REVIEW', agent2_id, NOW() - INTERVAL '15 days', NOW() - INTERVAL '12 days'),

    -- ST3: Draft sale of Row House re5
    (st3_id, re5_id,
     'Arjun Kapoor Malhotra', 'OWNER', owner1_id,
     'Rajesh Gupta Investments', investor_id,
     'Ravi Shankar Properties', 'INDIVIDUAL', agent1_id,
     sp3_id, bp3_id,
     NULL, NULL, 'REF-SALE-JH-003',
     NULL, 'REF-BROK-JH-003',
     NULL, NULL,
     'DRAFT', agent1_id, NOW() - INTERVAL '7 days', NOW() - INTERVAL '7 days')
    ON CONFLICT DO NOTHING;

    -- =============================================
    -- RENTAL TRANSACTION RECORDS (3 records)
    -- rt1: approved, rt2 & rt3: in-progress
    -- =============================================
    INSERT INTO rental_transaction_records (
        id, re_record_id, leaser_name, leaser_type, leaser_user_id,
        tenant_name, tenant_user_id,
        agent_name, agent_type, agent_user_id,
        rental_pricing_id, brokerage_pricing_id,
        rental_timestamp, rental_price_fixed_timestamp, rental_price_reference,
        brokerage_price_fixed_timestamp, brokerage_price_reference,
        escrow_references, money_flow_audit_trail,
        approval_status, created_by_user_id, created_at, updated_at)
    VALUES
    -- RT1: Approved rental of Commercial Building re3
    (rt1_id, re3_id,
     'JH Commercial Holdings Pvt Ltd', 'OWNER', NULL,
     'Ashok Kumar Joshi', tenant1_id,
     'Ravi Shankar Properties', 'INDIVIDUAL', agent1_id,
     rp1_id, bp4_id,
     NOW() - INTERVAL '18 days', NOW() - INTERVAL '19 days', 'REF-RENT-JH-001',
     NOW() - INTERVAL '19 days', 'REF-BROK-RENT-JH-001',
     'ESC-RENT-001-SBI-2024', 'NEFT-RENT-001|SEC-DEP-001',
     'APPROVED', agent1_id, NOW() - INTERVAL '20 days', NOW() - INTERVAL '18 days'),

    -- RT2: In-review rental of Office Space re7
    (rt2_id, re7_id,
     'Prestige Constructions Pvt Ltd', 'OWNER', developer_id,
     'Kavitha Srinivasan Pillai', tenant2_id,
     'Meena Iyer Realtors', 'INDIVIDUAL', agent2_id,
     rp2_id, bp5_id,
     NULL, NOW() - INTERVAL '8 days', 'REF-RENT-JH-002',
     NOW() - INTERVAL '8 days', 'REF-BROK-RENT-JH-002',
     'ESC-RENT-002-AXIS-2024', NULL,
     'IN_REVIEW', agent2_id, NOW() - INTERVAL '10 days', NOW() - INTERVAL '8 days'),

    -- RT3: Draft rental of Flat re2
    (rt3_id, re2_id,
     'Deepika Reddy Nambiar', 'OWNER', owner2_id,
     'Ashok Kumar Joshi', tenant1_id,
     'Ravi Shankar Properties', 'INDIVIDUAL', agent1_id,
     rp3_id, bp6_id,
     NULL, NULL, 'REF-RENT-JH-003',
     NULL, 'REF-BROK-RENT-JH-003',
     NULL, NULL,
     'DRAFT', agent1_id, NOW() - INTERVAL '5 days', NOW() - INTERVAL '5 days')
    ON CONFLICT DO NOTHING;

    -- =============================================
    -- DISPUTE RECORDS (2 records)
    -- =============================================
    INSERT INTO dispute_records (
        id, re_record_id,
        claimant_name, claimant_type, claimant_user_id,
        respondent_name, respondent_type, respondent_user_id,
        surveyor_user_id, surveyor_remarks, surveyor_document_path,
        approval_status, created_by_user_id, created_at, updated_at)
    VALUES
    -- DR1: Boundary dispute on Plot re4
    (dr1_id, re4_id,
     'Sunil Verma Agarwal', 'INDIVIDUAL', owner3_id,
     'Unnamed Neighbour', 'INDIVIDUAL', NULL,
     surveyor_id, 'Boundary stones re-verified. FMB sketch re-drawn. Claimant''s title deed appears valid.',
     '/documents/disputes/dr1_fmb_sketch.pdf',
     'IN_REVIEW', vro_id, NOW() - INTERVAL '12 days', NOW() - INTERVAL '8 days'),

    -- DR2: Ownership dispute on Agricultural Land re6
    (dr2_id, re6_id,
     'Deepika Reddy Nambiar', 'INDIVIDUAL', owner2_id,
     'Telangana State Land Board', 'CORPORATE', NULL,
     surveyor_id, 'Land was previously classified as assigned land. Records being verified with CCLA.',
     '/documents/disputes/dr2_land_records.pdf',
     'DRAFT', vro_id, NOW() - INTERVAL '5 days', NOW() - INTERVAL '5 days')
    ON CONFLICT DO NOTHING;

    -- =============================================
    -- PROJECT RECORD (1 record)
    -- =============================================
    INSERT INTO project_records (
        id, project_name, developer_name, developer_type, developer_user_id,
        source_re_record_id, outcome_re_record_id,
        agent_name, agent_user_id,
        approval_status, created_by_user_id, created_at, updated_at)
    VALUES
    (pr1_id,
     'Jubilee Hills Premium Residences Phase 1',
     'Prestige Constructions Pvt Ltd', 'CORPORATE', developer_id,
     re6_id, NULL,
     'Ravi Shankar Properties', agent1_id,
     'DRAFT', agent1_id, NOW() - INTERVAL '3 days', NOW() - INTERVAL '3 days')
    ON CONFLICT DO NOTHING;

    -- =============================================
    -- APPROVAL WORKFLOW STEPS
    -- =============================================

    -- RE_REGISTRATION workflow for re1 (APPROVED - all steps done)
    INSERT INTO approval_workflow_steps (id, entity_type, entity_id, function_type, step_number,
                                         required_role, required_user_id, approver_user_id, approver_name,
                                         status, digital_signature, remarks, signed_at, created_at)
    VALUES
    (uuid_generate_v4(), 'RE_RECORD', re1_id, 'RE_REGISTRATION', 1,
     'TAHSILDAR', tahsildar_id, tahsildar_id, 'Priya Sharma Reddy',
     'APPROVED', 'SIG-RE1-STEP1-TAHSILDAR', 'Land records verified and approved.',
     NOW() - INTERVAL '29 days', NOW() - INTERVAL '30 days'),

    (uuid_generate_v4(), 'RE_RECORD', re1_id, 'RE_REGISTRATION', 2,
     'RDO', rdo_id, rdo_id, 'Venkata Rao Chaturvedi',
     'APPROVED', 'SIG-RE1-STEP2-RDO', 'Revenue records verified. Approved.',
     NOW() - INTERVAL '28 days', NOW() - INTERVAL '30 days'),

    (uuid_generate_v4(), 'RE_RECORD', re1_id, 'RE_REGISTRATION', 3,
     'ADDITIONAL_COLLECTOR', addl_collector_id, addl_collector_id, 'Anjali Mehta Singh',
     'APPROVED', 'SIG-RE1-STEP3-ADDLCOL', 'District records verified.',
     NOW() - INTERVAL '27 days', NOW() - INTERVAL '30 days'),

    (uuid_generate_v4(), 'RE_RECORD', re1_id, 'RE_REGISTRATION', 4,
     'DISTRICT_COLLECTOR', dist_collector_id, dist_collector_id, 'Srinivas Rao Pillai',
     'APPROVED', 'SIG-RE1-STEP4-DC', 'Final district approval granted.',
     NOW() - INTERVAL '26 days', NOW() - INTERVAL '30 days'),

    (uuid_generate_v4(), 'RE_RECORD', re1_id, 'RE_REGISTRATION', 5,
     'SPECIAL_CHIEF_SECRETARY', scs_id, scs_id, 'Kiran Kumar Naidu',
     'APPROVED', 'SIG-RE1-STEP5-SCS', 'State level approval. Registration complete.',
     NOW() - INTERVAL '25 days', NOW() - INTERVAL '30 days');

    -- RE_REGISTRATION workflow for re2 (APPROVED)
    INSERT INTO approval_workflow_steps (id, entity_type, entity_id, function_type, step_number,
                                         required_role, required_user_id, approver_user_id, approver_name,
                                         status, digital_signature, remarks, signed_at, created_at)
    VALUES
    (uuid_generate_v4(), 'RE_RECORD', re2_id, 'RE_REGISTRATION', 1,
     'TAHSILDAR', tahsildar_id, tahsildar_id, 'Priya Sharma Reddy',
     'APPROVED', 'SIG-RE2-STEP1-TAHSILDAR', 'Apartment records verified.',
     NOW() - INTERVAL '25 days', NOW() - INTERVAL '28 days'),

    (uuid_generate_v4(), 'RE_RECORD', re2_id, 'RE_REGISTRATION', 2,
     'RDO', rdo_id, rdo_id, 'Venkata Rao Chaturvedi',
     'APPROVED', 'SIG-RE2-STEP2-RDO', 'Revenue approval.',
     NOW() - INTERVAL '24 days', NOW() - INTERVAL '28 days'),

    (uuid_generate_v4(), 'RE_RECORD', re2_id, 'RE_REGISTRATION', 3,
     'ADDITIONAL_COLLECTOR', addl_collector_id, addl_collector_id, 'Anjali Mehta Singh',
     'APPROVED', 'SIG-RE2-STEP3-ADDLCOL', 'District verified.',
     NOW() - INTERVAL '23 days', NOW() - INTERVAL '28 days'),

    (uuid_generate_v4(), 'RE_RECORD', re2_id, 'RE_REGISTRATION', 4,
     'DISTRICT_COLLECTOR', dist_collector_id, dist_collector_id, 'Srinivas Rao Pillai',
     'APPROVED', 'SIG-RE2-STEP4-DC', 'District collector approved.',
     NOW() - INTERVAL '22 days', NOW() - INTERVAL '28 days'),

    (uuid_generate_v4(), 'RE_RECORD', re2_id, 'RE_REGISTRATION', 5,
     'SPECIAL_CHIEF_SECRETARY', scs_id, scs_id, 'Kiran Kumar Naidu',
     'APPROVED', 'SIG-RE2-STEP5-SCS', 'State approval. Complete.',
     NOW() - INTERVAL '21 days', NOW() - INTERVAL '28 days');

    -- RE_REGISTRATION workflow for re4 (IN_REVIEW - partially approved)
    INSERT INTO approval_workflow_steps (id, entity_type, entity_id, function_type, step_number,
                                         required_role, required_user_id, approver_user_id, approver_name,
                                         status, digital_signature, remarks, signed_at, created_at)
    VALUES
    (uuid_generate_v4(), 'RE_RECORD', re4_id, 'RE_REGISTRATION', 1,
     'TAHSILDAR', tahsildar_id, tahsildar_id, 'Priya Sharma Reddy',
     'APPROVED', 'SIG-RE4-STEP1-TAHSILDAR', 'Initial review done.',
     NOW() - INTERVAL '10 days', NOW() - INTERVAL '14 days'),

    (uuid_generate_v4(), 'RE_RECORD', re4_id, 'RE_REGISTRATION', 2,
     'RDO', rdo_id, NULL, NULL,
     'PENDING', NULL, NULL, NULL, NOW() - INTERVAL '14 days'),

    (uuid_generate_v4(), 'RE_RECORD', re4_id, 'RE_REGISTRATION', 3,
     'ADDITIONAL_COLLECTOR', addl_collector_id, NULL, NULL,
     'PENDING', NULL, NULL, NULL, NOW() - INTERVAL '14 days'),

    (uuid_generate_v4(), 'RE_RECORD', re4_id, 'RE_REGISTRATION', 4,
     'DISTRICT_COLLECTOR', dist_collector_id, NULL, NULL,
     'PENDING', NULL, NULL, NULL, NOW() - INTERVAL '14 days'),

    (uuid_generate_v4(), 'RE_RECORD', re4_id, 'RE_REGISTRATION', 5,
     'SPECIAL_CHIEF_SECRETARY', scs_id, NULL, NULL,
     'PENDING', NULL, NULL, NULL, NOW() - INTERVAL '14 days');

    -- SALE_TRANSACTION workflow for st1 (APPROVED - all steps done)
    INSERT INTO approval_workflow_steps (id, entity_type, entity_id, function_type, step_number,
                                         required_role, required_user_id, approver_user_id, approver_name,
                                         status, digital_signature, remarks, signed_at, created_at)
    VALUES
    (uuid_generate_v4(), 'SALE_TRANSACTION', st1_id, 'SALE_TRANSACTION', 1,
     'OWNER', owner1_id, owner1_id, 'Arjun Kapoor Malhotra',
     'APPROVED', 'SIG-ST1-STEP1-SELLER', 'Seller confirms the sale.',
     NOW() - INTERVAL '29 days', NOW() - INTERVAL '30 days'),

    (uuid_generate_v4(), 'SALE_TRANSACTION', st1_id, 'SALE_TRANSACTION', 2,
     'OWNER', investor_id, investor_id, 'Rajesh Gupta Investments',
     'APPROVED', 'SIG-ST1-STEP2-BUYER', 'Buyer confirms purchase.',
     NOW() - INTERVAL '28 days', NOW() - INTERVAL '30 days'),

    (uuid_generate_v4(), 'SALE_TRANSACTION', st1_id, 'SALE_TRANSACTION', 3,
     'TAHSILDAR', tahsildar_id, tahsildar_id, 'Priya Sharma Reddy',
     'APPROVED', 'SIG-ST1-STEP3-TAHSILDAR', 'Mandal office verified.',
     NOW() - INTERVAL '27 days', NOW() - INTERVAL '30 days'),

    (uuid_generate_v4(), 'SALE_TRANSACTION', st1_id, 'SALE_TRANSACTION', 4,
     'RDO', rdo_id, rdo_id, 'Venkata Rao Chaturvedi',
     'APPROVED', 'SIG-ST1-STEP4-RDO', 'Revenue office verified.',
     NOW() - INTERVAL '26 days', NOW() - INTERVAL '30 days'),

    (uuid_generate_v4(), 'SALE_TRANSACTION', st1_id, 'SALE_TRANSACTION', 5,
     'ADDITIONAL_COLLECTOR', addl_collector_id, addl_collector_id, 'Anjali Mehta Singh',
     'APPROVED', 'SIG-ST1-STEP5-ADDLCOL', 'Additional collector approved.',
     NOW() - INTERVAL '25 days', NOW() - INTERVAL '30 days'),

    (uuid_generate_v4(), 'SALE_TRANSACTION', st1_id, 'SALE_TRANSACTION', 6,
     'DISTRICT_COLLECTOR', dist_collector_id, dist_collector_id, 'Srinivas Rao Pillai',
     'APPROVED', 'SIG-ST1-STEP6-DC', 'District collector final approval.',
     NOW() - INTERVAL '26 days', NOW() - INTERVAL '30 days'),

    (uuid_generate_v4(), 'SALE_TRANSACTION', st1_id, 'SALE_TRANSACTION', 7,
     'SPECIAL_CHIEF_SECRETARY', scs_id, scs_id, 'Kiran Kumar Naidu',
     'APPROVED', 'SIG-ST1-STEP7-SCS', 'State approval.',
     NOW() - INTERVAL '25 days', NOW() - INTERVAL '30 days'),

    (uuid_generate_v4(), 'SALE_TRANSACTION', st1_id, 'SALE_TRANSACTION', 8,
     'AGENT', agent1_id, agent1_id, 'Ravi Shankar Properties',
     'APPROVED', 'SIG-ST1-STEP8-AGENT', 'Agent final signature.',
     NOW() - INTERVAL '25 days', NOW() - INTERVAL '30 days');

    -- SALE_TRANSACTION workflow for st2 (IN_REVIEW - partially approved)
    INSERT INTO approval_workflow_steps (id, entity_type, entity_id, function_type, step_number,
                                         required_role, required_user_id, approver_user_id, approver_name,
                                         status, digital_signature, remarks, signed_at, created_at)
    VALUES
    (uuid_generate_v4(), 'SALE_TRANSACTION', st2_id, 'SALE_TRANSACTION', 1,
     'OWNER', owner2_id, owner2_id, 'Deepika Reddy Nambiar',
     'APPROVED', 'SIG-ST2-STEP1-SELLER', 'Seller signed.',
     NOW() - INTERVAL '14 days', NOW() - INTERVAL '15 days'),

    (uuid_generate_v4(), 'SALE_TRANSACTION', st2_id, 'SALE_TRANSACTION', 2,
     'OWNER', analyst_id, analyst_id, 'Lakshmi Prasanna Kothari',
     'APPROVED', 'SIG-ST2-STEP2-BUYER', 'Buyer signed.',
     NOW() - INTERVAL '13 days', NOW() - INTERVAL '15 days'),

    (uuid_generate_v4(), 'SALE_TRANSACTION', st2_id, 'SALE_TRANSACTION', 3,
     'TAHSILDAR', tahsildar_id, NULL, NULL,
     'PENDING', NULL, NULL, NULL, NOW() - INTERVAL '15 days'),

    (uuid_generate_v4(), 'SALE_TRANSACTION', st2_id, 'SALE_TRANSACTION', 4,
     'RDO', rdo_id, NULL, NULL,
     'PENDING', NULL, NULL, NULL, NOW() - INTERVAL '15 days'),

    (uuid_generate_v4(), 'SALE_TRANSACTION', st2_id, 'SALE_TRANSACTION', 5,
     'ADDITIONAL_COLLECTOR', addl_collector_id, NULL, NULL,
     'PENDING', NULL, NULL, NULL, NOW() - INTERVAL '15 days'),

    (uuid_generate_v4(), 'SALE_TRANSACTION', st2_id, 'SALE_TRANSACTION', 6,
     'DISTRICT_COLLECTOR', dist_collector_id, NULL, NULL,
     'PENDING', NULL, NULL, NULL, NOW() - INTERVAL '15 days'),

    (uuid_generate_v4(), 'SALE_TRANSACTION', st2_id, 'SALE_TRANSACTION', 7,
     'SPECIAL_CHIEF_SECRETARY', scs_id, NULL, NULL,
     'PENDING', NULL, NULL, NULL, NOW() - INTERVAL '15 days'),

    (uuid_generate_v4(), 'SALE_TRANSACTION', st2_id, 'SALE_TRANSACTION', 8,
     'AGENT', agent2_id, NULL, NULL,
     'PENDING', NULL, NULL, NULL, NOW() - INTERVAL '15 days');

    -- RENTAL_TRANSACTION workflow for rt1 (APPROVED)
    INSERT INTO approval_workflow_steps (id, entity_type, entity_id, function_type, step_number,
                                         required_role, required_user_id, approver_user_id, approver_name,
                                         status, digital_signature, remarks, signed_at, created_at)
    VALUES
    (uuid_generate_v4(), 'RENTAL_TRANSACTION', rt1_id, 'RENTAL_TRANSACTION', 1,
     'OWNER', NULL, NULL, 'JH Commercial Holdings Pvt Ltd',
     'APPROVED', 'SIG-RT1-STEP1-LEASER', 'Leaser confirmed.',
     NOW() - INTERVAL '19 days', NOW() - INTERVAL '20 days'),

    (uuid_generate_v4(), 'RENTAL_TRANSACTION', rt1_id, 'RENTAL_TRANSACTION', 2,
     'TENANT', tenant1_id, tenant1_id, 'Ashok Kumar Joshi',
     'APPROVED', 'SIG-RT1-STEP2-TENANT', 'Tenant confirmed.',
     NOW() - INTERVAL '19 days', NOW() - INTERVAL '20 days'),

    (uuid_generate_v4(), 'RENTAL_TRANSACTION', rt1_id, 'RENTAL_TRANSACTION', 3,
     'TAHSILDAR', tahsildar_id, tahsildar_id, 'Priya Sharma Reddy',
     'APPROVED', 'SIG-RT1-STEP3-TAHSILDAR', 'Mandal verified.',
     NOW() - INTERVAL '18 days', NOW() - INTERVAL '20 days'),

    (uuid_generate_v4(), 'RENTAL_TRANSACTION', rt1_id, 'RENTAL_TRANSACTION', 4,
     'RDO', rdo_id, rdo_id, 'Venkata Rao Chaturvedi',
     'APPROVED', 'SIG-RT1-STEP4-RDO', 'Revenue verified.',
     NOW() - INTERVAL '18 days', NOW() - INTERVAL '20 days'),

    (uuid_generate_v4(), 'RENTAL_TRANSACTION', rt1_id, 'RENTAL_TRANSACTION', 5,
     'AGENT', agent1_id, agent1_id, 'Ravi Shankar Properties',
     'APPROVED', 'SIG-RT1-STEP5-AGENT', 'Agent final sign-off.',
     NOW() - INTERVAL '18 days', NOW() - INTERVAL '20 days');

    -- RENTAL_TRANSACTION workflow for rt2 (IN_REVIEW - partially)
    INSERT INTO approval_workflow_steps (id, entity_type, entity_id, function_type, step_number,
                                         required_role, required_user_id, approver_user_id, approver_name,
                                         status, digital_signature, remarks, signed_at, created_at)
    VALUES
    (uuid_generate_v4(), 'RENTAL_TRANSACTION', rt2_id, 'RENTAL_TRANSACTION', 1,
     'OWNER', developer_id, developer_id, 'Prestige Constructions Pvt Ltd',
     'APPROVED', 'SIG-RT2-STEP1-LEASER', 'Leaser confirmed.',
     NOW() - INTERVAL '9 days', NOW() - INTERVAL '10 days'),

    (uuid_generate_v4(), 'RENTAL_TRANSACTION', rt2_id, 'RENTAL_TRANSACTION', 2,
     'TENANT', tenant2_id, NULL, NULL,
     'PENDING', NULL, NULL, NULL, NOW() - INTERVAL '10 days'),

    (uuid_generate_v4(), 'RENTAL_TRANSACTION', rt2_id, 'RENTAL_TRANSACTION', 3,
     'TAHSILDAR', tahsildar_id, NULL, NULL,
     'PENDING', NULL, NULL, NULL, NOW() - INTERVAL '10 days'),

    (uuid_generate_v4(), 'RENTAL_TRANSACTION', rt2_id, 'RENTAL_TRANSACTION', 4,
     'RDO', rdo_id, NULL, NULL,
     'PENDING', NULL, NULL, NULL, NOW() - INTERVAL '10 days'),

    (uuid_generate_v4(), 'RENTAL_TRANSACTION', rt2_id, 'RENTAL_TRANSACTION', 5,
     'AGENT', agent2_id, NULL, NULL,
     'PENDING', NULL, NULL, NULL, NOW() - INTERVAL '10 days');

    -- DISPUTE_RESOLUTION workflow for dr1 (IN_REVIEW - partially)
    INSERT INTO approval_workflow_steps (id, entity_type, entity_id, function_type, step_number,
                                         required_role, required_user_id, approver_user_id, approver_name,
                                         status, digital_signature, remarks, signed_at, created_at)
    VALUES
    (uuid_generate_v4(), 'DISPUTE_RECORD', dr1_id, 'DISPUTE_RESOLUTION', 1,
     'TAHSILDAR', tahsildar_id, tahsildar_id, 'Priya Sharma Reddy',
     'APPROVED', 'SIG-DR1-STEP1-TAHSILDAR', 'Initial hearing done. Referred to RDO.',
     NOW() - INTERVAL '10 days', NOW() - INTERVAL '12 days'),

    (uuid_generate_v4(), 'DISPUTE_RECORD', dr1_id, 'DISPUTE_RESOLUTION', 2,
     'RDO', rdo_id, NULL, NULL,
     'PENDING', NULL, NULL, NULL, NOW() - INTERVAL '12 days'),

    (uuid_generate_v4(), 'DISPUTE_RECORD', dr1_id, 'DISPUTE_RESOLUTION', 3,
     'ADDITIONAL_COLLECTOR', addl_collector_id, NULL, NULL,
     'PENDING', NULL, NULL, NULL, NOW() - INTERVAL '12 days'),

    (uuid_generate_v4(), 'DISPUTE_RECORD', dr1_id, 'DISPUTE_RESOLUTION', 4,
     'DISTRICT_COLLECTOR', dist_collector_id, NULL, NULL,
     'PENDING', NULL, NULL, NULL, NOW() - INTERVAL '12 days'),

    (uuid_generate_v4(), 'DISPUTE_RECORD', dr1_id, 'DISPUTE_RESOLUTION', 5,
     'SPECIAL_CHIEF_SECRETARY', scs_id, NULL, NULL,
     'PENDING', NULL, NULL, NULL, NOW() - INTERVAL '12 days');

END $$;
