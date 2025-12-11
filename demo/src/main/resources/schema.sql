-- Database schema for Employee Management System
-- FPT Company Employee Table

CREATE TABLE IF NOT EXISTS employees (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    salary DOUBLE NOT NULL
);

-- Sample data for testing
INSERT INTO employees (name, salary) VALUES 
    ('Nguyen Van A', 15000000),
    ('Tran Thi B', 20000000),
    ('Le Van C', 18000000);

