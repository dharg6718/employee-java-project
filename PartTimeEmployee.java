import java.time.LocalDate;

/**
 * Part-time Employee class
 * Demonstrates polymorphism with different salary calculation
 */
class PartTimeEmployee extends Employee {
    private double hourlyRate;
    private int hoursWorked;
    
    /**
     * Constructor for Part-time Employee
     */
    public PartTimeEmployee(int id, String name, String department, String designation, 
                           LocalDate joiningDate, double hourlyRate, int hoursWorked) {
        super(id, name, department, designation, joiningDate);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }
    
    // Getters
    public double getHourlyRate() {
        return hourlyRate;
    }
    
    public int getHoursWorked() {
        return hoursWorked;
    }
    
    // Setters
    public void setHoursWorked(int hoursWorked) {
        this.hoursWorked = hoursWorked;
    }
    
    /**
     * Override abstract method to calculate gross salary
     * Salary = Hourly Rate × Hours Worked
     */
    @Override
    public double calculateSalary() {
        return hourlyRate * hoursWorked;
    }
    
    /**
     * Get breakdown of salary components
     */
    public String getSalaryBreakdown() {
        StringBuilder breakdown = new StringBuilder();
        breakdown.append("\n--- Salary Breakdown ---\n");
        breakdown.append(String.format("Hourly Rate:         ₹%.2f\n", hourlyRate));
        breakdown.append(String.format("Hours Worked:        %d hours\n", hoursWorked));
        breakdown.append("------------------------\n");
        breakdown.append(String.format("Gross Salary:        ₹%.2f\n", calculateSalary()));
        return breakdown.toString();
    }
}
