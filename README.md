# 💼 Employee Payroll Management System

A comprehensive Java-based payroll management system demonstrating core OOP concepts, file handling, and database integration.

---

## 📋 Features

### ✅ Implemented Features

1. **Employee Management**
   - Abstract Employee class with common attributes
   - Full-time and Part-time employee types
   - Employee ID, Name, Department, Designation, Joining Date

2. **Salary Calculation**
   - Full-time: Basic Salary + HRA + Transport + Medical Allowance
   - Part-time: Hourly Rate × Hours Worked
   - Method overriding for polymorphic salary calculation

3. **Tax Deduction (Tiered)**
   - 5% for salary < ₹50,000
   - 10% for salary ₹50,000 - ₹100,000
   - 20% for salary > ₹100,000

4. **Payslip Generation**
   - Console display with formatted output
   - File generation (text format)
   - Complete salary breakdown
   - Tax details and net salary

5. **MySQL Database Integration** (Optional)
   - Store employee details
   - Track payslip history
   - CRUD operations
   - Fetch employee data for payroll

---

## 🎯 OOP Concepts Demonstrated

| Concept | Implementation |
|---------|---------------|
| **Abstraction** | Abstract `Employee` class with abstract `calculateSalary()` method |
| **Inheritance** | `FullTimeEmployee` and `PartTimeEmployee` extend `Employee` |
| **Encapsulation** | Private fields with public getters |
| **Polymorphism** | Method overriding in `calculateSalary()` |
| **File Handling** | Payslip generation to text files |
| **Date/Time API** | `java.time.LocalDate` for dates |
| **Collections** | `ArrayList` to manage employees |
| **JDBC** | MySQL database integration |

---

## 📁 Project Structure

```
java java projaed/
│
├── Employee.java              # Abstract base class
├── FullTimeEmployee.java      # Full-time employee implementation
├── PartTimeEmployee.java      # Part-time employee implementation
├── PayrollSystem.java         # Payroll processing logic
├── Main.java                  # Main application with menu
├── DatabaseManager.java       # MySQL JDBC operations
├── setup_database.sql         # SQL script to create database
└── README.md                  # This file
```

---

## 🚀 How to Run

### Prerequisites
- Java JDK 8 or higher
- MySQL Server (optional, for database features)
- MySQL Connector/J (JDBC driver)

### Basic Run (Without Database)

```bash
# Navigate to project directory
cd "c:\Users\HP\java java projaed"

# Compile all Java files
javac *.java

# Run the application
java Main
```

### With Database Integration

1. **Install MySQL Server**
   ```bash
   # Download from: https://dev.mysql.com/downloads/mysql/
   ```

2. **Create Database**
   ```sql
   mysql -u root -p
   CREATE DATABASE payroll_db;
   USE payroll_db;
   SOURCE setup_database.sql;
   ```

3. **Download MySQL Connector/J**
   ```bash
   # Download from: https://dev.mysql.com/downloads/connector/j/
   # Extract mysql-connector-j-8.x.x.jar
   ```

4. **Update Database Credentials**
   Edit `DatabaseManager.java`:
   ```java
   private static final String DB_USER = "your_username";
   private static final String DB_PASSWORD = "your_password";
   ```

5. **Compile with JDBC**
   ```bash
   javac -cp .;mysql-connector-j-8.x.x.jar *.java
   java -cp .;mysql-connector-j-8.x.x.jar Main
   ```

---

## 🎮 Usage Guide

### Main Menu Options

```
1. Add New Employee       → Add full-time or part-time employees
2. View All Employees     → Display all employees with salary info
3. Generate Payslip       → Create payslip for specific employee
4. Process Payroll        → Generate payslips for all employees
5. Search Employee        → Find employee by ID
6. Exit                   → Close application
```

### Sample Workflow

1. **Run the application**
   - System loads with 5 pre-defined employees

2. **View all employees** (Option 2)
   - See list of employees with gross salaries

3. **Generate payslip** (Option 3)
   - Enter employee ID: `101`
   - Enter month: `January`
   - Enter year: `2026`
   - Payslip displayed on console + saved to file

4. **Add new employee** (Option 1)
   - Choose type: Full-time or Part-time
   - Enter employee details
   - Employee added to system

---

## 📊 Sample Output

### Console Payslip
```
╔════════════════════════════════════════════════════════════╗
║              EMPLOYEE PAYSLIP - JANUARY 2026               ║
╚════════════════════════════════════════════════════════════╝

EMPLOYEE DETAILS:
─────────────────────────────────────────────────────────────
Employee ID:         101
Employee Name:       Rajesh Kumar
Department:          IT
Designation:         Senior Developer
Joining Date:        2020-05-15

--- Salary Breakdown ---
Basic Salary:        ₹60000.00
HRA:                 ₹18000.00
Transport Allowance: ₹5000.00
Medical Allowance:   ₹3000.00
------------------------
Gross Salary:        ₹86000.00

DEDUCTIONS:
─────────────────────────────────────────────────────────────
Tax Deducted:        ₹8600.00 (10%)
─────────────────────────────────────────────────────────────

SUMMARY:
═════════════════════════════════════════════════════════════
Gross Salary:        ₹86000.00
Total Deductions:    ₹8600.00
─────────────────────────────────────────────────────────────
NET SALARY:          ₹77400.00
═════════════════════════════════════════════════════════════
```

### Generated Files
- `payslip_101_January_2026.txt`
- `payslip_102_January_2026.txt`
- etc.

---

## 🗄️ Database Schema

### Tables

#### `full_time_employees`
| Column | Type | Description |
|--------|------|-------------|
| id | INT | Primary Key |
| name | VARCHAR(100) | Employee name |
| department | VARCHAR(50) | Department |
| designation | VARCHAR(50) | Job title |
| joining_date | DATE | Date of joining |
| basic_salary | DECIMAL(10,2) | Basic salary |
| hra | DECIMAL(10,2) | House rent allowance |
| transport_allowance | DECIMAL(10,2) | Transport allowance |
| medical_allowance | DECIMAL(10,2) | Medical allowance |

#### `part_time_employees`
| Column | Type | Description |
|--------|------|-------------|
| id | INT | Primary Key |
| name | VARCHAR(100) | Employee name |
| department | VARCHAR(50) | Department |
| designation | VARCHAR(50) | Job title |
| joining_date | DATE | Date of joining |
| hourly_rate | DECIMAL(10,2) | Rate per hour |
| hours_worked | INT | Total hours worked |

#### `payslips`
| Column | Type | Description |
|--------|------|-------------|
| id | INT | Auto-increment PK |
| employee_id | INT | Employee reference |
| month | VARCHAR(20) | Month |
| year | INT | Year |
| gross_salary | DECIMAL(10,2) | Total before tax |
| tax | DECIMAL(10,2) | Tax deducted |
| net_salary | DECIMAL(10,2) | Salary after tax |
| generated_date | DATE | Payslip creation date |

---

## 🔧 Customization

### Modify Tax Rates
Edit in `PayrollSystem.java`:
```java
private static final double TAX_RATE_LOW = 0.05;     // 5%
private static final double TAX_RATE_MEDIUM = 0.10;  // 10%
private static final double TAX_RATE_HIGH = 0.20;    // 20%
```

### Add More Allowances
Extend `FullTimeEmployee.java`:
```java
private double bonusAllowance;
private double overtimeAllowance;

@Override
public double calculateSalary() {
    return basicSalary + hra + transportAllowance + 
           medicalAllowance + bonusAllowance + overtimeAllowance;
}
```

---

## 📚 Learning Outcomes

✅ **Abstract Classes** - Creating reusable base classes  
✅ **Inheritance** - Extending functionality  
✅ **Polymorphism** - Method overriding for different behaviors  
✅ **Encapsulation** - Protecting data with access modifiers  
✅ **File I/O** - Writing payslips to text files  
✅ **Date/Time API** - Working with LocalDate  
✅ **Collections** - Managing employee lists  
✅ **JDBC** - Database connectivity and operations  
✅ **Exception Handling** - Managing errors gracefully  
✅ **User Input** - Scanner for interactive menus  

---

## 🎓 Project Concepts

| Feature | Java Concept |
|---------|-------------|
| Employee Details | Abstract Class, Encapsulation |
| Salary Calculation | Method Overriding, OOP |
| Tax Deduction | Arithmetic, Business Logic |
| Payslip | File Handling |
| Database Storage | JDBC / MySQL |
| Date of Joining | java.time.LocalDate |
| Employee List | ArrayList, Collections |
| User Interaction | Scanner, Console I/O |

---

## 🐛 Troubleshooting

### Issue: "Class not found"
**Solution:** Make sure all `.java` files are compiled:
```bash
javac *.java
```

### Issue: "SQLException: Access denied"
**Solution:** Update database credentials in `DatabaseManager.java`

### Issue: "ClassNotFoundException: com.mysql.cj.jdbc.Driver"
**Solution:** Add MySQL Connector to classpath:
```bash
javac -cp .;mysql-connector-j-8.x.x.jar *.java
```

---

## 🔮 Future Enhancements

- [ ] GUI using JavaFX or Swing
- [ ] PDF payslip generation
- [ ] Email payslips to employees
- [ ] Leave management integration
- [ ] Attendance tracking
- [ ] Performance-based bonuses
- [ ] Multi-currency support
- [ ] RESTful API for web integration

---

## 👨‍💻 Author

Created as a comprehensive demonstration of Java OOP concepts for educational purposes.

---

## 📄 License

This project is open-source and available for educational use.

---

## 🙏 Acknowledgments

- Java Documentation
- MySQL Documentation
- OOP Design Patterns

---

**Happy Coding! 🚀**
