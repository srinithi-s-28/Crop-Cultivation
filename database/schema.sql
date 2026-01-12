-- Crop Cultivation Database Schema
CREATE DATABASE IF NOT EXISTS crop_cultivation_db;
USE crop_cultivation_db;

-- Users table for authentication
CREATE TABLE users (
    username VARCHAR(50) PRIMARY KEY,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    role ENUM('FARMER', 'ADMIN') DEFAULT 'FARMER',
    phone VARCHAR(15),
    address TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Fields table
CREATE TABLE fields (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    field_name VARCHAR(100) NOT NULL,
    location VARCHAR(255),
    area_hectares DECIMAL(10,2) NOT NULL,
    soil_type VARCHAR(50),
    owner_username VARCHAR(50) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (owner_username) REFERENCES users(username) ON DELETE CASCADE
);

-- Crops table
CREATE TABLE crops (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    crop_name VARCHAR(100) NOT NULL,
    variety VARCHAR(100),
    growth_duration_days INT NOT NULL,
    planting_season VARCHAR(50),
    description TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Crop schedules table
CREATE TABLE crop_schedules (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    field_id BIGINT NOT NULL,
    crop_id BIGINT NOT NULL,
    planting_date DATE NOT NULL,
    expected_harvest_date DATE NOT NULL,
    actual_harvest_date DATE,
    status ENUM('PLANNED', 'PLANTED', 'GROWING', 'HARVESTED') DEFAULT 'PLANNED',
    notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (field_id) REFERENCES fields(id) ON DELETE CASCADE,
    FOREIGN KEY (crop_id) REFERENCES crops(id) ON DELETE CASCADE
);

-- Fertilizers table
CREATE TABLE fertilizers (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    fertilizer_name VARCHAR(100) NOT NULL,
    type VARCHAR(50),
    composition VARCHAR(255),
    application_rate VARCHAR(100),
    description TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Fertilizer applications table
CREATE TABLE fertilizer_applications (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    schedule_id BIGINT NOT NULL,
    fertilizer_id BIGINT NOT NULL,
    application_date DATE NOT NULL,
    quantity_kg DECIMAL(10,2) NOT NULL,
    application_method VARCHAR(100),
    notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (schedule_id) REFERENCES crop_schedules(id) ON DELETE CASCADE,
    FOREIGN KEY (fertilizer_id) REFERENCES fertilizers(id) ON DELETE CASCADE
);

-- Field observations table
CREATE TABLE field_observations (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    schedule_id BIGINT NOT NULL,
    observation_date DATE NOT NULL,
    growth_stage VARCHAR(50),
    plant_height_cm DECIMAL(5,2),
    health_status ENUM('EXCELLENT', 'GOOD', 'FAIR', 'POOR') DEFAULT 'GOOD',
    pest_issues TEXT,
    disease_issues TEXT,
    weather_conditions VARCHAR(255),
    notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (schedule_id) REFERENCES crop_schedules(id) ON DELETE CASCADE
);

-- Insert sample data
INSERT INTO crops (crop_name, variety, growth_duration_days, planting_season, description) VALUES
('Rice', 'Basmati', 120, 'Kharif', 'Long grain aromatic rice'),
('Wheat', 'Durum', 150, 'Rabi', 'High protein wheat variety'),
('Corn', 'Sweet Corn', 90, 'Summer', 'Sweet corn for fresh consumption'),
('Tomato', 'Hybrid', 75, 'All Season', 'High yield hybrid tomato'),
('Cotton', 'Bt Cotton', 180, 'Kharif', 'Genetically modified cotton');

INSERT INTO fertilizers (fertilizer_name, type, composition, application_rate, description) VALUES
('NPK 10-26-26', 'Chemical', 'N:10%, P:26%, K:26%', '200-250 kg/hectare', 'Balanced fertilizer for all crops'),
('Urea', 'Chemical', 'N:46%', '100-150 kg/hectare', 'Nitrogen rich fertilizer'),
('DAP', 'Chemical', 'N:18%, P:46%', '150-200 kg/hectare', 'Phosphorus rich fertilizer'),
('Organic Compost', 'Organic', 'Mixed nutrients', '2-3 tons/hectare', 'Natural organic fertilizer'),
('Potash', 'Chemical', 'K:60%', '50-100 kg/hectare', 'Potassium rich fertilizer');