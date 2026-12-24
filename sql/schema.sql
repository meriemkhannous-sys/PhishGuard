
-- ==========================================
-- PHISHGUARD - DATABASE SCHEMA
-- ==========================================

-- 1. Create database
CREATE DATABASE IF NOT EXISTS phishguard
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE phishguard;


-- ==========================================
-- 2. USERS TABLE
-- ==========================================

CREATE TABLE IF NOT EXISTS users (
                                     id INT AUTO_INCREMENT PRIMARY KEY,
                                     username VARCHAR(50) NOT NULL UNIQUE,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL DEFAULT 'USER'
    );


-- ==========================================
-- 3. ANALYSES TABLE
-- ==========================================

CREATE TABLE IF NOT EXISTS analyses (
                                        id INT AUTO_INCREMENT PRIMARY KEY,
                                        user_id INT NOT NULL,
                                        email_content TEXT NOT NULL,
                                        score INT NOT NULL DEFAULT 0,
                                        risk_level VARCHAR(20) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_analysis_user
    FOREIGN KEY (user_id)
    REFERENCES users(id)
    ON DELETE CASCADE
    );


-- ==========================================
-- 4. INDICATORS TABLE
-- ==========================================

CREATE TABLE IF NOT EXISTS indicators (
                                          id INT AUTO_INCREMENT PRIMARY KEY,
                                          analysis_id INT NOT NULL,
                                          type VARCHAR(50) NOT NULL,
    description TEXT NOT NULL,

    CONSTRAINT fk_indicator_analysis
    FOREIGN KEY (analysis_id)
    REFERENCES analyses(id)
    ON DELETE CASCADE
    );


-- ==========================================
-- 5. REPORTS TABLE
-- ==========================================

CREATE TABLE IF NOT EXISTS reports (
                                       id INT AUTO_INCREMENT PRIMARY KEY,
                                       user_id INT NOT NULL,
                                       analysis_id INT NOT NULL,
                                       message TEXT NOT NULL,
                                       status VARCHAR(30) NOT NULL DEFAULT 'PENDING',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_report_user
    FOREIGN KEY (user_id)
    REFERENCES users(id)
    ON DELETE CASCADE,

    CONSTRAINT fk_report_analysis
    FOREIGN KEY (analysis_id)
    REFERENCES analyses(id)
    ON DELETE CASCADE
    );


-- ==========================================
-- END OF PHISHGUARD SCHEMA
-- ==========================================
3