-- ============================================================
-- CleanDrop AI – Sample / Seed Data
-- Run after schema.sql
-- ============================================================

USE cleandrop_db;

-- ─── Admin seed data (password: admin123 – BCrypt encoded) ───
INSERT INTO admin (loginname, password, fullname, email, contact, address, gender)
VALUES (
    'admin',
    '$2a$10$7EqJtq98hPqEX7fNZaFWoO5M4T5hUlWyQDGaBscFWBGg2kGy3HvLm',
    'Super Admin',
    'admin@cleandrop.com',
    '9876543210',
    '123 Admin Street, Tech City',
    'MALE'
);

-- ─── Customer seed data (password: customer123 – BCrypt encoded) ───
INSERT INTO customer (loginname, password, fullname, email, contact, address, gender)
VALUES (
    'john_doe',
    '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lh/y',
    'John Doe',
    'john@example.com',
    '9123456780',
    '45 Oak Lane, Greenfield',
    'MALE'
),(
    'jane_smith',
    '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lh/y',
    'Jane Smith',
    'jane@example.com',
    '9234567890',
    '78 Maple Avenue, Sunville',
    'FEMALE'
);

-- ─── Product seed data ───
INSERT INTO product (name, type, price, features, description, stock)
VALUES
('AquaPure Pro 5000',    'RO+UV+UF', 14999.00, 'RO, UV, UF, Mineral Enhancer, 7-Stage Purification', 'Advanced 7-stage purification with mineral enhancer for healthy drinking water.',     50),
('CleanDrop Basic 2000', 'UV',        4999.00, 'UV Purification, 4-Stage, Wall Mountable',            'Compact UV purifier ideal for municipal water supply.',                              80),
('PureFlow Ultra 8000',  'RO+UV',     9999.00, 'RO+UV, Smart Filter Alert, 6-Stage, 12L Tank',       '6-stage purification with 12-litre storage tank and smart filter change alert.',     30),
('HydroGuard 3500',      'RO',        7499.00, 'RO Purification, 5-Stage, 10L Tank',                 'Reliable 5-stage RO purifier with 10-litre capacity, suitable for all water types.', 60),
('NanoFilter Elite',     'NF+UV',    19999.00, 'NanoFiltration, UV, Copper Infusion, IoT Enabled',   'Premium nano-filtration purifier with copper infusion and IoT monitoring.',            20);

-- ─── Chatbot FAQ seed data ───
INSERT INTO chatbot (a_id, c_id, faq, response)
VALUES
(1, NULL, 'What types of water purifiers do you offer?', 'We offer RO, UV, UF, RO+UV, RO+UV+UF, and NanoFiltration purifiers. Browse our Product page to see the full range.'),
(1, NULL, 'How do I place an order?', 'Simply create an account, browse our products, click "Order Now" on your chosen purifier, and follow the checkout steps.'),
(1, NULL, 'What payment methods are accepted?', 'We accept UPI, Credit/Debit Card, and Net Banking. All transactions are secured and encrypted.'),
(1, NULL, 'How do I cancel my order?', 'You can cancel a PENDING order from your Order History page within 24 hours of placing it.'),
(1, NULL, 'How long does delivery take?', 'Standard delivery takes 5–7 business days. You will receive an email with tracking details after your order is accepted.'),
(1, NULL, 'Which purifier is best for hard water?', 'For hard water we recommend our RO-based purifiers such as AquaPure Pro 5000 or HydroGuard 3500. They remove dissolved salts and heavy metals.'),
(1, NULL, 'Do you offer AMC (Annual Maintenance Contract)?', 'Yes! Contact our support team via the chatbot or email at support@cleandrop.com to learn about our AMC plans.'),
(1, NULL, 'How often should I change the filter?', 'Typically every 6–12 months depending on water quality and usage. Our smart purifiers send automatic filter-change alerts.'),
(1, NULL, 'What is your return policy?', 'We offer a 7-day return policy for defective products. Please raise a request from your profile page or contact support.'),
(1, NULL, 'How do I track my order status?', 'Log in and visit the Order History page. Each order shows a real-time status: Pending, Accepted, Delivered, etc.');
