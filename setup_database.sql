-- ============================================
-- Employee Payroll System - Database Setup
-- ============================================

-- Create database
CREATE DATABASE IF NOT EXISTS payroll_db;
USE payroll_db;

-- ============================================
-- Table: full_time_employees
-- ============================================
CREATE TABLE IF NOT EXISTS full_time_employees (
    id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    department VARCHAR(50),
    designation VARCHAR(50),
    joining_date DATE,
    basic_salary DECIMAL(10,2) NOT NULL,
    hra DECIMAL(10,2) DEFAULT 0,
    transport_allowance DECIMAL(10,2) DEFAULT 0,
    medical_allowance DECIMAL(10,2) DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- ============================================
-- Table: part_time_employees
-- ============================================
CREATE TABLE IF NOT EXISTS part_time_employees (
    id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    department VARCHAR(50),
    designation VARCHAR(50),
    joining_date DATE,
    hourly_rate DECIMAL(10,2) NOT NULL,
    hours_worked INT DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- ============================================
-- Table: payslips
-- ============================================
CREATE TABLE IF NOT EXISTS payslips (
    id INT AUTO_INCREMENT PRIMARY KEY,
    employee_id INT NOT NULL,
    month VARCHAR(20) NOT NULL,
    year INT NOT NULL,
    gross_salary DECIMAL(10,2) NOT NULL,
    tax DECIMAL(10,2) NOT NULL,
    net_salary DECIMAL(10,2) NOT NULL,
    generated_date DATE NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_employee (employee_id),
    INDEX idx_month_year (month, year)
);

-- ============================================
-- Insert Sample Data - Full-time Employees
-- ============================================
INSERT INTO full_time_employees 
(id, name, department, designation, joining_date, basic_salary, hra, transport_allowance, medical_allowance) 
VALUES
(101, 'Rajesh Kumar', 'IT', 'Senior Developer', '2020-05-15', 60000, 18000, 5000, 3000),
(102, 'Priya Sharma', 'HR', 'HR Manager', '2019-03-10', 75000, 22500, 6000, 4000),
(103, 'Amit Patel', 'Finance', 'Accountant', '2021-08-20', 45000, 13500, 4000, 2500),
(104, 'Neha Gupta', 'IT', 'Team Lead', '2018-01-15', 85000, 25500, 7000, 5000),
(105, 'Suresh Reddy', 'Sales', 'Sales Manager', '2020-11-01', 70000, 21000, 5500, 3500);

-- ============================================
-- Insert Sample Data - Part-time Employees
-- ============================================
INSERT INTO part_time_employees 
(id, name, department, designation, joining_date, hourly_rate, hours_worked) 
VALUES
(201, 'Sneha Reddy', 'Marketing', 'Content Writer', '2023-01-05', 500, 120),
(202, 'Vikram Singh', 'IT', 'UI/UX Designer', '2022-11-12', 800, 100),
(203, 'Anita Desai', 'HR', 'Recruiter', '2023-06-20', 600, 80),
(204, 'Karthik Rao', 'IT', 'QA Tester', '2022-09-15', 450, 140);

-- ============================================
-- Useful Queries
-- ============================================

-- View all full-time employees with calculated gross salary
SELECT 
    id,
    name,
    department,
    designation,
    (basic_salary + hra + transport_allowance + medical_allowance) AS gross_salary
FROM full_time_employees
ORDER BY gross_salary DESC;

-- View all part-time employees with calculated gross salary
SELECT 
    id,
    name,
    department,
    designation,
    (hourly_rate * hours_worked) AS gross_salary
FROM part_time_employees
ORDER BY gross_salary DESC;

-- Get department-wise employee count
SELECT 
    department,
    COUNT(*) as employee_count,
    'Full-time' as type
FROM full_time_employees
GROUP BY department
UNION ALL
SELECT 
    department,
    COUNT(*) as employee_count,
    'Part-time' as type
FROM part_time_employees
GROUP BY department
ORDER BY department, type;

-- Get payslip history for a specific employee
-- SELECT * FROM payslips WHERE employee_id = 101 ORDER BY year DESC, month DESC;

-- Get total payroll cost for a month
-- SELECT 
--     month,
--     year,
--     SUM(gross_salary) as total_gross,
--     SUM(tax) as total_tax,
--     SUM(net_salary) as total_net
-- FROM payslips
-- WHERE month = 'January' AND year = 2026
-- GROUP BY month, year;

-- ============================================
-- Grant Permissions (Optional)
-- ============================================
-- CREATE USER 'payroll_user'@'localhost' IDENTIFIED BY 'secure_password';
-- GRANT ALL PRIVILEGES ON payroll_db.* TO 'payroll_user'@'localhost';
-- FLUSH PRIVILEGES;

-- ============================================
-- Success Message
-- ============================================
SELECT 'Database setup completed successfully!' AS Status;
SELECT COUNT(*) AS 'Full-time Employees' FROM full_time_employees;
SELECT COUNT(*) AS 'Part-time Employees' FROM part_time_employees;
