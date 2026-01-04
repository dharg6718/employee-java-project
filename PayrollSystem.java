import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * PayrollSystem class - Handles payroll operations
 * Demonstrates File Handling and Business Logic
 */
class PayrollSystem {
    private static final double TAX_RATE_LOW = 0.05;     // 5% for salary < 50000
    private static final double TAX_RATE_MEDIUM = 0.10;  // 10% for salary 50000-100000
    private static final double TAX_RATE_HIGH = 0.20;    // 20% for salary > 100000
    
    /**
     * Calculate tax based on salary slabs
     * Demonstrates real-world tax calculation logic
     */
    public double calculateTax(double grossSalary) {
        if (grossSalary < 50000) {
            return grossSalary * TAX_RATE_LOW;
        } else if (grossSalary <= 100000) {
            return grossSalary * TAX_RATE_MEDIUM;
        } else {
            return grossSalary * TAX_RATE_HIGH;
        }
    }
    
    /**
     * Calculate net salary after tax deduction
     */
    public double calculateNetSalary(Employee employee) {
        double grossSalary = employee.calculateSalary();
        double tax = calculateTax(grossSalary);
        return grossSalary - tax;
    }
    
    /**
     * Generate payslip and save to file
     * Demonstrates File Handling
     */
    public void generatePayslip(Employee employee, String month, int year) {
        try {
            // Create filename with employee ID and month
            String filename = "payslip_" + employee.getId() + "_" + month + "_" + year + ".txt";
            FileWriter writer = new FileWriter(filename);
            
            // Calculate salary components
            double grossSalary = employee.calculateSalary();
            double tax = calculateTax(grossSalary);
            double netSalary = grossSalary - tax;
            
            // Write payslip content
            writer.write("╔════════════════════════════════════════════════════════════╗\n");
            writer.write("║              EMPLOYEE PAYSLIP - " + month.toUpperCase() + " " + year + "                ║\n");
            writer.write("╚════════════════════════════════════════════════════════════╝\n\n");
            
            writer.write("EMPLOYEE DETAILS:\n");
            writer.write("─────────────────────────────────────────────────────────────\n");
            writer.write(String.format("Employee ID:         %d\n", employee.getId()));
            writer.write(String.format("Employee Name:       %s\n", employee.getName()));
            writer.write(String.format("Department:          %s\n", employee.getDepartment()));
            writer.write(String.format("Designation:         %s\n", employee.getDesignation()));
            writer.write(String.format("Joining Date:        %s\n", employee.getJoiningDate()));
            writer.write(String.format("Payslip Date:        %s\n\n", LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MMM-yyyy"))));
            
            // Add salary breakdown for full-time employees
            if (employee instanceof FullTimeEmployee) {
                writer.write(((FullTimeEmployee) employee).getSalaryBreakdown());
            } else if (employee instanceof PartTimeEmployee) {
                writer.write(((PartTimeEmployee) employee).getSalaryBreakdown());
            }
            
            writer.write("\nDEDUCTIONS:\n");
            writer.write("─────────────────────────────────────────────────────────────\n");
            writer.write(String.format("Tax Deducted:        ₹%.2f (%.0f%%)\n", tax, getTaxPercentage(grossSalary) * 100));
            writer.write("─────────────────────────────────────────────────────────────\n\n");
            
            writer.write("SUMMARY:\n");
            writer.write("═════════════════════════════════════════════════════════════\n");
            writer.write(String.format("Gross Salary:        ₹%.2f\n", grossSalary));
            writer.write(String.format("Total Deductions:    ₹%.2f\n", tax));
            writer.write(String.format("─────────────────────────────────────────────────────────────\n"));
            writer.write(String.format("NET SALARY:          ₹%.2f\n", netSalary));
            writer.write("═════════════════════════════════════════════════════════════\n\n");
            
            writer.write("Note: This is a computer-generated payslip. No signature required.\n");
            writer.write("Generated on: " + LocalDate.now() + "\n");
            
            writer.close();
            
            System.out.println("✅ Payslip generated successfully: " + filename);
            
        } catch (IOException e) {
            System.out.println("❌ Error generating payslip: " + e.getMessage());
        }
    }
    
    /**
     * Display payslip on console
     */
    public void displayPayslip(Employee employee, String month, int year) {
        double grossSalary = employee.calculateSalary();
        double tax = calculateTax(grossSalary);
        double netSalary = grossSalary - tax;
        
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║              EMPLOYEE PAYSLIP - " + month.toUpperCase() + " " + year + "                ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");
        
        System.out.println("EMPLOYEE DETAILS:");
        System.out.println("─────────────────────────────────────────────────────────────");
        System.out.printf("Employee ID:         %d\n", employee.getId());
        System.out.printf("Employee Name:       %s\n", employee.getName());
        System.out.printf("Department:          %s\n", employee.getDepartment());
        System.out.printf("Designation:         %s\n", employee.getDesignation());
        System.out.printf("Joining Date:        %s\n", employee.getJoiningDate());
        System.out.printf("Payslip Date:        %s\n", LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MMM-yyyy")));
        
        // Display salary breakdown
        if (employee instanceof FullTimeEmployee) {
            System.out.print(((FullTimeEmployee) employee).getSalaryBreakdown());
        } else if (employee instanceof PartTimeEmployee) {
            System.out.print(((PartTimeEmployee) employee).getSalaryBreakdown());
        }
        
        System.out.println("\nDEDUCTIONS:");
        System.out.println("─────────────────────────────────────────────────────────────");
        System.out.printf("Tax Deducted:        ₹%.2f (%.0f%%)\n", tax, getTaxPercentage(grossSalary) * 100);
        System.out.println("─────────────────────────────────────────────────────────────\n");
        
        System.out.println("SUMMARY:");
        System.out.println("═════════════════════════════════════════════════════════════");
        System.out.printf("Gross Salary:        ₹%.2f\n", grossSalary);
        System.out.printf("Total Deductions:    ₹%.2f\n", tax);
        System.out.println("─────────────────────────────────────────────────────────────");
        System.out.printf("NET SALARY:          ₹%.2f\n", netSalary);
        System.out.println("═════════════════════════════════════════════════════════════\n");
    }
    
    /**
     * Helper method to get tax percentage
     */
    private double getTaxPercentage(double grossSalary) {
        if (grossSalary < 50000) {
            return TAX_RATE_LOW;
        } else if (grossSalary <= 100000) {
            return TAX_RATE_MEDIUM;
        } else {
            return TAX_RATE_HIGH;
        }
    }
    
    /**
     * Process payroll for an employee
     */
    public void processPayroll(Employee employee, String month, int year) {
        System.out.println("\n🔄 Processing payroll for: " + employee.getName());
        displayPayslip(employee, month, year);
        generatePayslip(employee, month, year);
    }
}
