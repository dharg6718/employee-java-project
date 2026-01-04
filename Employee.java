import java.time.LocalDate;

/**
 * Abstract Employee class - Base for all employee types
 * Demonstrates Abstraction and Encapsulation
 */
abstract class Employee {
    protected int id;
    protected String name;
    protected String department;
    protected String designation;
    protected LocalDate joiningDate;
    
    /**
     * Constructor to initialize common employee attributes
     */
    public Employee(int id, String name, String department, String designation, LocalDate joiningDate) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.designation = designation;
        this.joiningDate = joiningDate;
    }
    
    // Getters
    public int getId() {
        return id;
    }
    
    public String getName() {
        return name;
    }
    
    public String getDepartment() {
        return department;
    }
    
    public String getDesignation() {
        return designation;
    }
    
    public LocalDate getJoiningDate() {
        return joiningDate;
    }
    
    /**
     * Abstract method - must be implemented by subclasses
     * Calculates gross salary based on employee type
     */
    public abstract double calculateSalary();
    
    /**
     * Display employee basic information
     */
    public void displayInfo() {
        System.out.println("=====================================");
        System.out.println("Employee ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Designation: " + designation);
        System.out.println("Joining Date: " + joiningDate);
        System.out.println("=====================================");
    }
}
