import java.time.LocalDate;

/**
 * Full-time Employee class
 * Demonstrates Inheritance and Method Overriding
 */
class FullTimeEmployee extends Employee {
    private double basicSalary;
    private double hra;  // House Rent Allowance
    private double transportAllowance;
    private double medicalAllowance;
    
    /**
     * Constructor for Full-time Employee
     */
    public FullTimeEmployee(int id, String name, String department, String designation, 
                           LocalDate joiningDate, double basicSalary, double hra, 
                           double transportAllowance, double medicalAllowance) {
        super(id, name, department, designation, joiningDate);
        this.basicSalary = basicSalary;
        this.hra = hra;
        this.transportAllowance = transportAllowance;
        this.medicalAllowance = medicalAllowance;
    }
    
    // Getters
    public double getBasicSalary() {
        return basicSalary;
    }
    
    public double getHra() {
        return hra;
    }
    
    public double getTransportAllowance() {
        return transportAllowance;
    }
    
    public double getMedicalAllowance() {
        return medicalAllowance;
    }
    
    /**
     * Override abstract method to calculate gross salary
     * Gross Salary = Basic + HRA + Transport + Medical
     */
    @Override
    public double calculateSalary() {
        return basicSalary + hra + transportAllowance + medicalAllowance;
    }
    
    /**
     * Get breakdown of salary components
     */
    public String getSalaryBreakdown() {
        StringBuilder breakdown = new StringBuilder();
        breakdown.append("\n--- Salary Breakdown ---\n");
        breakdown.append(String.format("Basic Salary:        ₹%.2f\n", basicSalary));
        breakdown.append(String.format("HRA:                 ₹%.2f\n", hra));
        breakdown.append(String.format("Transport Allowance: ₹%.2f\n", transportAllowance));
        breakdown.append(String.format("Medical Allowance:   ₹%.2f\n", medicalAllowance));
        breakdown.append("------------------------\n");
        breakdown.append(String.format("Gross Salary:        ₹%.2f\n", calculateSalary()));
        return breakdown.toString();
    }
}
