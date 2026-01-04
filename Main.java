import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Main class to demonstrate the Employee Payroll System
 * Shows all OOP concepts and features
 */
public class Main {
    private static PayrollSystem payrollSystem = new PayrollSystem();
    private static List<Employee> employees = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("         EMPLOYEE PAYROLL MANAGEMENT SYSTEM");
        System.out.println("═══════════════════════════════════════════════════════════\n");
        
        // Add some sample employees
        initializeSampleData();
        
        // Main menu loop
        boolean running = true;
        while (running) {
            displayMenu();
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    addEmployee();
                    break;
                case 2:
                    viewAllEmployees();
                    break;
                case 3:
                    generatePayslipForEmployee();
                    break;
                case 4:
                    processPayrollForAll();
                    break;
                case 5:
                    searchEmployee();
                    break;
                case 6:
                    System.out.println("\n👋 Thank you for using Payroll System. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("❌ Invalid choice! Please try again.");
            }
        }
        
        scanner.close();
    }
    
    /**
     * Initialize system with sample employee data
     */
    private static void initializeSampleData() {
        System.out.println("📋 Loading sample employee data...\n");
        
        // Full-time employees
        employees.add(new FullTimeEmployee(
            101, "Rajesh Kumar", "IT", "Senior Developer",
            LocalDate.of(2020, 5, 15), 60000, 18000, 5000, 3000
        ));
        
        employees.add(new FullTimeEmployee(
            102, "Priya Sharma", "HR", "HR Manager",
            LocalDate.of(2019, 3, 10), 75000, 22500, 6000, 4000
        ));
        
        employees.add(new FullTimeEmployee(
            103, "Amit Patel", "Finance", "Accountant",
            LocalDate.of(2021, 8, 20), 45000, 13500, 4000, 2500
        ));
        
        // Part-time employees
        employees.add(new PartTimeEmployee(
            201, "Sneha Reddy", "Marketing", "Content Writer",
            LocalDate.of(2023, 1, 5), 500, 120
        ));
        
        employees.add(new PartTimeEmployee(
            202, "Vikram Singh", "IT", "UI/UX Designer",
            LocalDate.of(2022, 11, 12), 800, 100
        ));
        
        System.out.println("✅ Loaded " + employees.size() + " employees successfully!\n");
    }
    
    /**
     * Display main menu
     */
    private static void displayMenu() {
        System.out.println("\n═══════════════════ MAIN MENU ═══════════════════");
        System.out.println("1. Add New Employee");
        System.out.println("2. View All Employees");
        System.out.println("3. Generate Payslip for Employee");
        System.out.println("4. Process Payroll for All Employees");
        System.out.println("5. Search Employee by ID");
        System.out.println("6. Exit");
        System.out.println("═════════════════════════════════════════════════");
    }
    
    /**
     * Add a new employee
     */
    private static void addEmployee() {
        System.out.println("\n📝 ADD NEW EMPLOYEE");
        System.out.println("─────────────────────────────────────────────────");
        System.out.println("Select Employee Type:");
        System.out.println("1. Full-time Employee");
        System.out.println("2. Part-time Employee");
        
        int type = getIntInput("Enter choice: ");
        
        int id = getIntInput("Enter Employee ID: ");
        scanner.nextLine(); // consume newline
        
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter Department: ");
        String department = scanner.nextLine();
        
        System.out.print("Enter Designation: ");
        String designation = scanner.nextLine();
        
        System.out.print("Enter Joining Date (YYYY-MM-DD): ");
        String dateStr = scanner.nextLine();
        LocalDate joiningDate = LocalDate.parse(dateStr);
        
        if (type == 1) {
            double basicSalary = getDoubleInput("Enter Basic Salary: ");
            double hra = getDoubleInput("Enter HRA: ");
            double transportAllowance = getDoubleInput("Enter Transport Allowance: ");
            double medicalAllowance = getDoubleInput("Enter Medical Allowance: ");
            
            employees.add(new FullTimeEmployee(id, name, department, designation, 
                joiningDate, basicSalary, hra, transportAllowance, medicalAllowance));
        } else if (type == 2) {
            double hourlyRate = getDoubleInput("Enter Hourly Rate: ");
            int hoursWorked = getIntInput("Enter Hours Worked: ");
            
            employees.add(new PartTimeEmployee(id, name, department, designation, 
                joiningDate, hourlyRate, hoursWorked));
        } else {
            System.out.println("❌ Invalid employee type!");
            return;
        }
        
        System.out.println("✅ Employee added successfully!");
    }
    
    /**
     * View all employees
     */
    private static void viewAllEmployees() {
        System.out.println("\n📋 ALL EMPLOYEES");
        System.out.println("═════════════════════════════════════════════════════════════");
        
        if (employees.isEmpty()) {
            System.out.println("No employees found!");
            return;
        }
        
        System.out.printf("%-6s %-20s %-15s %-20s %-12s %-12s\n", 
            "ID", "Name", "Department", "Designation", "Type", "Gross Salary");
        System.out.println("─────────────────────────────────────────────────────────────");
        
        for (Employee emp : employees) {
            String type = emp instanceof FullTimeEmployee ? "Full-time" : "Part-time";
            System.out.printf("%-6d %-20s %-15s %-20s %-12s ₹%-12.2f\n",
                emp.getId(), emp.getName(), emp.getDepartment(), 
                emp.getDesignation(), type, emp.calculateSalary());
        }
        
        System.out.println("═════════════════════════════════════════════════════════════");
        System.out.println("Total Employees: " + employees.size());
    }
    
    /**
     * Generate payslip for specific employee
     */
    private static void generatePayslipForEmployee() {
        int id = getIntInput("\nEnter Employee ID: ");
        Employee employee = findEmployeeById(id);
        
        if (employee == null) {
            System.out.println("❌ Employee not found!");
            return;
        }
        
        scanner.nextLine(); // consume newline
        System.out.print("Enter Month (e.g., January): ");
        String month = scanner.nextLine();
        
        int year = getIntInput("Enter Year: ");
        
        payrollSystem.processPayroll(employee, month, year);
    }
    
    /**
     * Process payroll for all employees
     */
    private static void processPayrollForAll() {
        if (employees.isEmpty()) {
            System.out.println("❌ No employees to process!");
            return;
        }
        
        scanner.nextLine(); // consume newline
        System.out.print("\nEnter Month (e.g., January): ");
        String month = scanner.nextLine();
        
        int year = getIntInput("Enter Year: ");
        
        System.out.println("\n🔄 Processing payroll for all employees...");
        
        for (Employee emp : employees) {
            payrollSystem.processPayroll(emp, month, year);
        }
        
        System.out.println("\n✅ Payroll processing completed for all employees!");
    }
    
    /**
     * Search employee by ID
     */
    private static void searchEmployee() {
        int id = getIntInput("\nEnter Employee ID to search: ");
        Employee employee = findEmployeeById(id);
        
        if (employee == null) {
            System.out.println("❌ Employee not found!");
            return;
        }
        
        employee.displayInfo();
        
        double grossSalary = employee.calculateSalary();
        double tax = payrollSystem.calculateTax(grossSalary);
        double netSalary = payrollSystem.calculateNetSalary(employee);
        
        System.out.printf("Gross Salary: ₹%.2f\n", grossSalary);
        System.out.printf("Tax: ₹%.2f\n", tax);
        System.out.printf("Net Salary: ₹%.2f\n", netSalary);
        System.out.println("=====================================");
    }
    
    /**
     * Find employee by ID
     */
    private static Employee findEmployeeById(int id) {
        for (Employee emp : employees) {
            if (emp.getId() == id) {
                return emp;
            }
        }
        return null;
    }
    
    /**
     * Helper method to get integer input
     */
    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input! " + prompt);
            scanner.next();
        }
        return scanner.nextInt();
    }
    
    /**
     * Helper method to get double input
     */
    private static double getDoubleInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextDouble()) {
            System.out.print("Invalid input! " + prompt);
            scanner.next();
        }
        return scanner.nextDouble();
    }
}
