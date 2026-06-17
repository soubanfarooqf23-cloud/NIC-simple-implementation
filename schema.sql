-- NIC System Database Schema

-- Drop tables if exist (in reverse order of dependencies)
DROP TABLE IF EXISTS fee;
DROP TABLE IF EXISTS person;
DROP TABLE IF EXISTS address;
DROP TABLE IF EXISTS demographic;
DROP TABLE IF EXISTS picture;
DROP TABLE IF EXISTS processing_queue;
DROP TABLE IF EXISTS application_info;
DROP TABLE IF EXISTS role_map;
DROP TABLE IF EXISTS roles;
DROP TABLE IF EXISTS users;
DROP TABLE IF EXISTS priority;

-- Users table
CREATE TABLE users (
    user_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_name VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    status ENUM('ACTIVE','INACTIVE','SUSPENDED') DEFAULT 'ACTIVE',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Roles table
CREATE TABLE roles (
    role_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    role_name VARCHAR(50) NOT NULL UNIQUE
);

-- Role mapping table
CREATE TABLE role_map (
    role_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,
    PRIMARY KEY (role_id, user_id),
    FOREIGN KEY (role_id) REFERENCES roles(role_id) ON DELETE CASCADE,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE
);

-- Priority table
CREATE TABLE priority (
    priority_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    p_name VARCHAR(50) NOT NULL UNIQUE
);

-- Application info table
CREATE TABLE application_info (
    tracking_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    priority_id BIGINT DEFAULT NULL,
    fee DECIMAL(10,2) DEFAULT 0.00,
    status ENUM('PENDING','PROCESSING','APPROVED','REJECTED') DEFAULT 'PENDING',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    FOREIGN KEY (priority_id) REFERENCES priority(priority_id) ON DELETE SET NULL
);

-- Processing queue table
CREATE TABLE processing_queue (
    pq_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    tracking_id BIGINT NOT NULL,
    status ENUM('IN_QUEUE','PROCESSING','VERIFICATION','PRINTING','CLOSURE') NOT NULL,
    stage VARCHAR(50),
    inserted_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (tracking_id) REFERENCES application_info(tracking_id) ON DELETE CASCADE
);

-- Picture table
CREATE TABLE picture (
    picture_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    tracking_id BIGINT NOT NULL,
    picture_content LONGBLOB NOT NULL,
    FOREIGN KEY (tracking_id) REFERENCES application_info(tracking_id) ON DELETE CASCADE
);

-- Demographic table
CREATE TABLE demographic (
    demographic_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    tracking_id BIGINT NOT NULL,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    date_of_birth DATE NOT NULL,
    gender ENUM('MALE','FEMALE','OTHER'),
    mother_name VARCHAR(150),
    father_name VARCHAR(150),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (tracking_id) REFERENCES application_info(tracking_id) ON DELETE CASCADE,
    UNIQUE (first_name, last_name, date_of_birth, mother_name, father_name)
);

-- Address table
CREATE TABLE address (
    address_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    tracking_id BIGINT NOT NULL,
    house_number VARCHAR(20),
    street VARCHAR(150),
    city VARCHAR(100),
    province VARCHAR(100),
    country VARCHAR(100),
    postal_code VARCHAR(20),
    FOREIGN KEY (tracking_id) REFERENCES application_info(tracking_id) ON DELETE CASCADE
);

-- Person table (for generated NICs)
CREATE TABLE person (
    person_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    date_of_birth DATE NOT NULL,
    gender ENUM('MALE','FEMALE','OTHER'),
    mother_name VARCHAR(150),
    father_name VARCHAR(150),
    generated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    generate_num CHAR(11) NOT NULL UNIQUE,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE
);

-- Fee table
CREATE TABLE fee (
    fee_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    fee_amount DECIMAL(10,2) NOT NULL DEFAULT 0.00,
    priority_id BIGINT NOT NULL,
    tracking_id BIGINT NOT NULL,
    FOREIGN KEY (priority_id) REFERENCES priority(priority_id) ON DELETE CASCADE,
    FOREIGN KEY (tracking_id) REFERENCES application_info(tracking_id) ON DELETE CASCADE
);

-- Insert initial roles
INSERT INTO roles (role_name) VALUES ('USER'), ('APPROVER'), ('ADMIN');

-- Insert sample priorities
INSERT INTO priority (p_name) VALUES ('NORMAL'), ('URGENT'), ('EMERGENCY');

-- Create admin user (password: admin123)
INSERT INTO users (user_name, password, status) 
VALUES ('admin', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'ACTIVE');

-- Assign ADMIN role to admin user
INSERT INTO role_map (role_id, user_id) VALUES (3, 1);

-- Create sample approver (password: approver123)
INSERT INTO users (user_name, password, status) 
VALUES ('approver', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'ACTIVE');

-- Assign APPROVER role
INSERT INTO role_map (role_id, user_id) VALUES (2, 2);

-- Create sample user (password: user123)
INSERT INTO users (user_name, password, status) 
VALUES ('user', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'ACTIVE');

-- Assign USER role
INSERT INTO role_map (role_id, user_id) VALUES (1, 3);
