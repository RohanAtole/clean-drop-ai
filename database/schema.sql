-- ============================================================
-- CleanDrop AI – Smart Water Purifier Management System
-- Database Schema (MySQL)
-- ============================================================

CREATE DATABASE IF NOT EXISTS cleandrop_db;
USE cleandrop_db;

-- ─────────────────────────────────────────────
-- Table: admin
-- Stores administrator account information
-- ─────────────────────────────────────────────
CREATE TABLE IF NOT EXISTS admin (
    a_id        BIGINT AUTO_INCREMENT PRIMARY KEY,
    loginname   VARCHAR(100) NOT NULL UNIQUE,
    password    VARCHAR(255) NOT NULL,
    fullname    VARCHAR(150) NOT NULL,
    email       VARCHAR(150) NOT NULL UNIQUE,
    contact     VARCHAR(20),
    address     TEXT,
    gender      ENUM('MALE', 'FEMALE', 'OTHER')
);

-- ─────────────────────────────────────────────
-- Table: customer
-- Stores customer account information
-- ─────────────────────────────────────────────
CREATE TABLE IF NOT EXISTS customer (
    c_id        BIGINT AUTO_INCREMENT PRIMARY KEY,
    loginname   VARCHAR(100) NOT NULL UNIQUE,
    password    VARCHAR(255) NOT NULL,
    fullname    VARCHAR(150) NOT NULL,
    email       VARCHAR(150) NOT NULL UNIQUE,
    contact     VARCHAR(20),
    address     TEXT,
    gender      ENUM('MALE', 'FEMALE', 'OTHER')
);

-- ─────────────────────────────────────────────
-- Table: product
-- Stores water purifier product information
-- ─────────────────────────────────────────────
CREATE TABLE IF NOT EXISTS product (
    pr_id       BIGINT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(200) NOT NULL,
    type        VARCHAR(100),
    price       DECIMAL(10, 2) NOT NULL,
    features    TEXT,
    description TEXT,
    stock       INT DEFAULT 0
);

-- ─────────────────────────────────────────────
-- Table: orders
-- Stores customer orders linked to products
-- ─────────────────────────────────────────────
CREATE TABLE IF NOT EXISTS orders (
    o_id        BIGINT AUTO_INCREMENT PRIMARY KEY,
    pr_id       BIGINT NOT NULL,
    c_id        BIGINT NOT NULL,
    order_date  DATE,
    order_time  TIME,
    status      ENUM('PENDING', 'ACCEPTED', 'REJECTED', 'CANCELLED', 'DELIVERED') DEFAULT 'PENDING',
    fare        DECIMAL(10, 2),
    FOREIGN KEY (pr_id) REFERENCES product(pr_id) ON DELETE RESTRICT,
    FOREIGN KEY (c_id) REFERENCES customer(c_id) ON DELETE RESTRICT
);

-- ─────────────────────────────────────────────
-- Table: payment
-- Stores payment records linked to orders
-- ─────────────────────────────────────────────
CREATE TABLE IF NOT EXISTS payment (
    p_id        BIGINT AUTO_INCREMENT PRIMARY KEY,
    o_id        BIGINT NOT NULL,
    c_id        BIGINT NOT NULL,
    amount      DECIMAL(10, 2) NOT NULL,
    method      ENUM('UPI', 'CARD', 'NET_BANKING') NOT NULL,
    status      ENUM('PENDING', 'SUCCESS', 'FAILED') DEFAULT 'PENDING',
    pay_date    DATE,
    FOREIGN KEY (o_id) REFERENCES orders(o_id) ON DELETE RESTRICT,
    FOREIGN KEY (c_id) REFERENCES customer(c_id) ON DELETE RESTRICT
);

-- ─────────────────────────────────────────────
-- Table: chatbot
-- Stores FAQ entries managed by admin; referenced by customer interactions
-- ─────────────────────────────────────────────
CREATE TABLE IF NOT EXISTS chatbot (
    chatbot_id  BIGINT AUTO_INCREMENT PRIMARY KEY,
    a_id        BIGINT,
    c_id        BIGINT,
    faq         TEXT NOT NULL,
    response    TEXT NOT NULL,
    FOREIGN KEY (a_id) REFERENCES admin(a_id) ON DELETE SET NULL,
    FOREIGN KEY (c_id) REFERENCES customer(c_id) ON DELETE SET NULL
);
