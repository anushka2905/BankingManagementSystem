-- ==============================================
-- 🏦 Schema Definition for Online Bank Application
-- Compatible with MySQL + Spring Boot + Hibernate
-- ==============================================

-- 1️⃣ Create schema if it doesn't exist
CREATE DATABASE IF NOT EXISTS online_bank;
USE online_bank;

-- 2️⃣ Create Account table
CREATE TABLE IF NOT EXISTS account (
    id BIGINT NOT NULL PRIMARY KEY,
    sort_code CHAR(8) NOT NULL,
    account_number CHAR(8) NOT NULL,
    current_balance DECIMAL(12,3) NOT NULL DEFAULT 0.000,
    bank_name VARCHAR(50) NOT NULL,
    owner_name VARCHAR(50) NOT NULL,
    UNIQUE (sort_code, account_number)
);

-- 3️⃣ Create Transaction Sequence (for legacy compatibility)
-- MySQL doesn’t support sequences natively like PostgreSQL,
-- so we’ll emulate it with AUTO_INCREMENT or Hibernate’s internal handling.
-- If you are using MySQL 8, you can omit this since Hibernate auto-generates IDs.
-- Just ensure your Transaction entity uses GenerationType.IDENTITY or TABLE.

-- 4️⃣ Create Transaction table
CREATE TABLE IF NOT EXISTS transaction (
    id BIGINT NOT NULL PRIMARY KEY,
    source_account_id BIGINT NOT NULL,
    target_account_id BIGINT NOT NULL,
    target_owner_name VARCHAR(50) NOT NULL,
    amount DECIMAL(12,3) NOT NULL,
    initiation_date TIMESTAMP NOT NULL,
    completion_date TIMESTAMP NULL,
    reference VARCHAR(255),
    latitude DOUBLE,
    longitude DOUBLE,
    CONSTRAINT fk_transaction_source FOREIGN KEY (source_account_id) REFERENCES account(id),
    CONSTRAINT fk_transaction_target FOREIGN KEY (target_account_id) REFERENCES account(id)
);
