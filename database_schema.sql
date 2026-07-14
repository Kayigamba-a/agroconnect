CREATE DATABASE IF NOT EXISTS agrimarket;
USE agrimarket;

DROP TABLE IF EXISTS Reports_and_Disputes;
DROP TABLE IF EXISTS Gov_Supply_Requests;
DROP TABLE IF EXISTS Agri_Jobs;
DROP TABLE IF EXISTS Crop_Listings;
DROP TABLE IF EXISTS Price_Trends;
DROP TABLE IF EXISTS Valid_Units;
DROP TABLE IF EXISTS Crop_Categories;
DROP TABLE IF EXISTS Users;

CREATE TABLE Users (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    full_name VARCHAR(100) NOT NULL,
    phone_number VARCHAR(20) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role ENUM('ADMIN', 'FARMER', 'BUYER', 'MARKET_OVERSIGHT', 'GOVERNMENT') NOT NULL,
    account_status ENUM('PENDING', 'APPROVED', 'SUSPENDED') DEFAULT 'PENDING',
    location VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE Crop_Categories (
    category_id INT PRIMARY KEY AUTO_INCREMENT,
    category_name VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE Valid_Units (
    unit_id INT PRIMARY KEY AUTO_INCREMENT,
    unit_name VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE Price_Trends (
    trend_id INT PRIMARY KEY AUTO_INCREMENT,
    category_name VARCHAR(100) NOT NULL,
    average_price DECIMAL(10,2) NOT NULL,
    is_flagged BOOLEAN DEFAULT FALSE,
    flag_reason VARCHAR(255),
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE Crop_Listings (
    listing_id INT PRIMARY KEY AUTO_INCREMENT,
    seller_id INT NOT NULL,
    category_name VARCHAR(50),
    crop_name VARCHAR(50) NOT NULL,
    quantity INT NOT NULL,
    unit_type VARCHAR(20),
    price_per_unit INT NOT NULL,
    FOREIGN KEY (seller_id) REFERENCES Users(user_id) ON DELETE CASCADE
);

CREATE TABLE Agri_Jobs (
    job_id INT PRIMARY KEY AUTO_INCREMENT,
    poster_id INT NOT NULL,
    service_type ENUM('TRANSPORT', 'LABOR', 'MACHINERY', 'SUPPLIES') NOT NULL,
    description TEXT,
    budget INT,
    status ENUM('OPEN', 'FILLED', 'EXPIRED') DEFAULT 'OPEN',
    FOREIGN KEY (poster_id) REFERENCES Users(user_id) ON DELETE CASCADE
);

CREATE TABLE Gov_Supply_Requests (
    request_id INT PRIMARY KEY AUTO_INCREMENT,
    farmer_id INT NOT NULL,
    supply_type ENUM('SEEDS', 'MANURE') NOT NULL,
    details VARCHAR(255),
    quantity_needed INT,
    request_status ENUM('SUBMITTED', 'IN_REVIEW', 'APPROVED', 'REJECTED') DEFAULT 'SUBMITTED',
    FOREIGN KEY (farmer_id) REFERENCES Users(user_id) ON DELETE CASCADE
);

CREATE TABLE Reports_and_Disputes (
    report_id INT PRIMARY KEY AUTO_INCREMENT,
    reporter_id INT NOT NULL,
    reported_user_id INT NOT NULL,
    reason TEXT NOT NULL,
    admin_action ENUM('NONE', 'WARNING', 'DEACTIVATED') DEFAULT 'NONE',
    status ENUM('OPEN', 'UNDER_REVIEW', 'RESOLVED') DEFAULT 'OPEN',
    admin_notes TEXT,
    reported_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (reporter_id) REFERENCES Users(user_id),
    FOREIGN KEY (reported_user_id) REFERENCES Users(user_id)
);

INSERT INTO Crop_Categories (category_name) VALUES
('Cereals'), ('Legumes'), ('Vegetables'), ('Fruits')
ON DUPLICATE KEY UPDATE category_name = VALUES(category_name);

INSERT INTO Valid_Units (unit_name) VALUES
('kg'), ('tons'), ('crates'), ('bags')
ON DUPLICATE KEY UPDATE unit_name = VALUES(unit_name);

INSERT INTO Price_Trends (category_name, average_price) VALUES
('Cereals', 550.00),
('Legumes', 800.00),
('Vegetables', 400.00),
('Fruits', 600.00);
