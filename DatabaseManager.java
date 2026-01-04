import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * DatabaseManager class for MySQL Integration
 * Demonstrates JDBC operations
 * 
 * SETUP INSTRUCTIONS:
 * 1. Install MySQL Server
 * 2. Download MySQL Connector/J (JDBC driver)
 * 3. Add mysql-connector-j-8.x.x.jar to your classpath
 * 4. Create database: CREATE DATABASE payroll_db;
 * 5. Update DB_URL, DB_USER, DB_PASSWORD below
 */
public class DatabaseManager {
    // Database credentials - UPDATE THESE
    private static final String DB_URL = "jdbc:mysql://localhost:3306/payroll_db";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "your_password";
    
    /**
     * Get database connection
     */
    private static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }
    
    /**
     * Create necessary tables in database
     */
    public static void createTables() {
        String createFullTimeTable = 
            "CREATE TABLE IF NOT EXISTS full_time_employees (" +
            "id INT PRIMARY KEY, " +
            "name VARCHAR(100) NOT NULL, " +
            "department VARCHAR(50), " +
            "designation VARCHAR(50), " +
            "joining_date DATE, " +
            "basic_salary DECIMAL(10,2), " +
            "hra DECIMAL(10,2), " +
            "transport_allowance DECIMAL(10,2), " +
            "medical_allowance DECIMAL(10,2)" +
            ")";
        
        String createPartTimeTable = 
            "CREATE TABLE IF NOT EXISTS part_time_employees (" +
            "id INT PRIMARY KEY, " +
            "name VARCHAR(100) NOT NULL, " +
            "department VARCHAR(50), " +
            "designation VARCHAR(50), " +
            "joining_date DATE, " +
            "hourly_rate DECIMAL(10,2), " +
            "hours_worked INT" +
            ")";
        
        String createPayslipTable = 
            "CREATE TABLE IF NOT EXISTS payslips (" +
            "id INT AUTO_INCREMENT PRIMARY KEY, " +
            "employee_id INT NOT NULL, " +
            "month VARCHAR(20), " +
            "year INT, " +
            "gross_salary DECIMAL(10,2), " +
            "tax DECIMAL(10,2), " +
            "net_salary DECIMAL(10,2), " +
            "generated_date DATE" +
            ")";
        
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            
            stmt.executeUpdate(createFullTimeTable);
            stmt.executeUpdate(createPartTimeTable);
            stmt.executeUpdate(createPayslipTable);
            
            System.out.println("✅ Database tables created successfully!");
            
        } catch (SQLException e) {
            System.out.println("❌ Error creating tables: " + e.getMessage());
        }
    }
    
    /**
     * Insert full-time employee into database
     */
    public static void insertFullTimeEmployee(FullTimeEmployee emp) {
        String sql = "INSERT INTO full_time_employees VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, emp.getId());
            pstmt.setString(2, emp.getName());
            pstmt.setString(3, emp.getDepartment());
            pstmt.setString(4, emp.getDesignation());
            pstmt.setDate(5, Date.valueOf(emp.getJoiningDate()));
            pstmt.setDouble(6, emp.getBasicSalary());
            pstmt.setDouble(7, emp.getHra());
            pstmt.setDouble(8, emp.getTransportAllowance());
            pstmt.setDouble(9, emp.getMedicalAllowance());
            
            pstmt.executeUpdate();
            System.out.println("✅ Full-time employee saved to database!");
            
        } catch (SQLException e) {
            System.out.println("❌ Error inserting employee: " + e.getMessage());
        }
    }
    
    /**
     * Insert part-time employee into database
     */
    public static void insertPartTimeEmployee(PartTimeEmployee emp) {
        String sql = "INSERT INTO part_time_employees VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, emp.getId());
            pstmt.setString(2, emp.getName());
            pstmt.setString(3, emp.getDepartment());
            pstmt.setString(4, emp.getDesignation());
            pstmt.setDate(5, Date.valueOf(emp.getJoiningDate()));
            pstmt.setDouble(6, emp.getHourlyRate());
            pstmt.setInt(7, emp.getHoursWorked());
            
            pstmt.executeUpdate();
            System.out.println("✅ Part-time employee saved to database!");
            
        } catch (SQLException e) {
            System.out.println("❌ Error inserting employee: " + e.getMessage());
        }
    }
    
    /**
     * Save payslip record to database
     */
    public static void savePayslip(int employeeId, String month, int year, 
                                   double grossSalary, double tax, double netSalary) {
        String sql = "INSERT INTO payslips (employee_id, month, year, gross_salary, tax, net_salary, generated_date) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, employeeId);
            pstmt.setString(2, month);
            pstmt.setInt(3, year);
            pstmt.setDouble(4, grossSalary);
            pstmt.setDouble(5, tax);
            pstmt.setDouble(6, netSalary);
            pstmt.setDate(7, Date.valueOf(LocalDate.now()));
            
            pstmt.executeUpdate();
            System.out.println("✅ Payslip record saved to database!");
            
        } catch (SQLException e) {
            System.out.println("❌ Error saving payslip: " + e.getMessage());
        }
    }
    
    /**
     * Fetch all full-time employees from database
     */
    public static List<FullTimeEmployee> getAllFullTimeEmployees() {
        List<FullTimeEmployee> employees = new ArrayList<>();
        String sql = "SELECT * FROM full_time_employees";
        
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                FullTimeEmployee emp = new FullTimeEmployee(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("department"),
                    rs.getString("designation"),
                    rs.getDate("joining_date").toLocalDate(),
                    rs.getDouble("basic_salary"),
                    rs.getDouble("hra"),
                    rs.getDouble("transport_allowance"),
                    rs.getDouble("medical_allowance")
                );
                employees.add(emp);
            }
            
        } catch (SQLException e) {
            System.out.println("❌ Error fetching employees: " + e.getMessage());
        }
        
        return employees;
    }
    
    /**
     * Fetch all part-time employees from database
     */
    public static List<PartTimeEmployee> getAllPartTimeEmployees() {
        List<PartTimeEmployee> employees = new ArrayList<>();
        String sql = "SELECT * FROM part_time_employees";
        
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                PartTimeEmployee emp = new PartTimeEmployee(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("department"),
                    rs.getString("designation"),
                    rs.getDate("joining_date").toLocalDate(),
                    rs.getDouble("hourly_rate"),
                    rs.getInt("hours_worked")
                );
                employees.add(emp);
            }
            
        } catch (SQLException e) {
            System.out.println("❌ Error fetching employees: " + e.getMessage());
        }
        
        return employees;
    }
    
    /**
     * Search employee by ID
     */
    public static Employee getEmployeeById(int id) {
        // Try full-time table first
        String sql = "SELECT * FROM full_time_employees WHERE id = ?";
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return new FullTimeEmployee(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("department"),
                    rs.getString("designation"),
                    rs.getDate("joining_date").toLocalDate(),
                    rs.getDouble("basic_salary"),
                    rs.getDouble("hra"),
                    rs.getDouble("transport_allowance"),
                    rs.getDouble("medical_allowance")
                );
            }
            
        } catch (SQLException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
        
        // Try part-time table
        sql = "SELECT * FROM part_time_employees WHERE id = ?";
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return new PartTimeEmployee(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("department"),
                    rs.getString("designation"),
                    rs.getDate("joining_date").toLocalDate(),
                    rs.getDouble("hourly_rate"),
                    rs.getInt("hours_worked")
                );
            }
            
        } catch (SQLException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
        
        return null;
    }
    
    /**
     * Update employee salary components
     */
    public static void updateFullTimeEmployeeSalary(int id, double basicSalary, 
                                                    double hra, double transportAllowance, 
                                                    double medicalAllowance) {
        String sql = "UPDATE full_time_employees SET basic_salary = ?, hra = ?, " +
                     "transport_allowance = ?, medical_allowance = ? WHERE id = ?";
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setDouble(1, basicSalary);
            pstmt.setDouble(2, hra);
            pstmt.setDouble(3, transportAllowance);
            pstmt.setDouble(4, medicalAllowance);
            pstmt.setInt(5, id);
            
            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("✅ Employee salary updated successfully!");
            } else {
                System.out.println("❌ Employee not found!");
            }
            
        } catch (SQLException e) {
            System.out.println("❌ Error updating salary: " + e.getMessage());
        }
    }
    
    /**
     * Get payslip history for an employee
     */
    public static void getPayslipHistory(int employeeId) {
        String sql = "SELECT * FROM payslips WHERE employee_id = ? ORDER BY year DESC, month DESC";
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, employeeId);
            ResultSet rs = pstmt.executeQuery();
            
            System.out.println("\n📋 Payslip History for Employee ID: " + employeeId);
            System.out.println("═════════════════════════════════════════════════════════════");
            System.out.printf("%-15s %-6s %-12s %-10s %-12s %-15s\n", 
                "Month", "Year", "Gross", "Tax", "Net", "Generated");
            System.out.println("─────────────────────────────────────────────────────────────");
            
            while (rs.next()) {
                System.out.printf("%-15s %-6d ₹%-11.2f ₹%-9.2f ₹%-11.2f %-15s\n",
                    rs.getString("month"),
                    rs.getInt("year"),
                    rs.getDouble("gross_salary"),
                    rs.getDouble("tax"),
                    rs.getDouble("net_salary"),
                    rs.getDate("generated_date")
                );
            }
            
            System.out.println("═════════════════════════════════════════════════════════════");
            
        } catch (SQLException e) {
            System.out.println("❌ Error fetching history: " + e.getMessage());
        }
    }
}
