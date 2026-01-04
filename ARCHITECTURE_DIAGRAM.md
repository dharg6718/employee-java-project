# 🏗️ Employee Payroll System - Architecture Diagram

## System Architecture

```
┌─────────────────────────────────────────────────────────────────────┐
│                         USER INTERFACE (Main.java)                  │
│  ┌────────────────────────────────────────────────────────────┐    │
│  │  1. Add Employee    4. Process Payroll                     │    │
│  │  2. View Employees  5. Search Employee                     │    │
│  │  3. Generate Payslip 6. Exit                               │    │
│  └────────────────────────────────────────────────────────────┘    │
└───────────────────────────────┬─────────────────────────────────────┘
                                │
                                ▼
┌─────────────────────────────────────────────────────────────────────┐
│                    BUSINESS LOGIC LAYER                             │
│  ┌──────────────────────────────────────────────────────────┐      │
│  │          PayrollSystem.java                              │      │
│  │  • calculateTax()                                        │      │
│  │  • calculateNetSalary()                                  │      │
│  │  • generatePayslip()                                     │      │
│  │  • displayPayslip()                                      │      │
│  │  • processPayroll()                                      │      │
│  └──────────────────────────────────────────────────────────┘      │
└───────────────────────────────┬─────────────────────────────────────┘
                                │
                                ▼
┌─────────────────────────────────────────────────────────────────────┐
│                        DATA MODEL LAYER                             │
│                                                                     │
│  ┌─────────────────────────────────────────────────────┐           │
│  │         Employee.java (Abstract Class)              │           │
│  │  ────────────────────────────────────────────────   │           │
│  │  Fields:                                            │           │
│  │  • int id                                           │           │
│  │  • String name                                      │           │
│  │  • String department                                │           │
│  │  • String designation                               │           │
│  │  • LocalDate joiningDate                            │           │
│  │  ────────────────────────────────────────────────   │           │
│  │  Abstract Methods:                                  │           │
│  │  • abstract double calculateSalary()                │           │
│  └────────────┬─────────────────────────┬──────────────┘           │
│               │                         │                          │
│               ▼                         ▼                          │
│  ┌────────────────────────┐  ┌────────────────────────┐           │
│  │ FullTimeEmployee.java  │  │ PartTimeEmployee.java  │           │
│  │ ────────────────────── │  │ ────────────────────── │           │
│  │ • basicSalary          │  │ • hourlyRate           │           │
│  │ • hra                  │  │ • hoursWorked          │           │
│  │ • transportAllowance   │  │                        │           │
│  │ • medicalAllowance     │  │ calculateSalary():     │           │
│  │                        │  │ rate × hours           │           │
│  │ calculateSalary():     │  │                        │           │
│  │ basic+hra+trans+med    │  │                        │           │
│  └────────────────────────┘  └────────────────────────┘           │
└─────────────────────────────────────────────────────────────────────┘
                                │
                                ▼
┌─────────────────────────────────────────────────────────────────────┐
│                   DATA PERSISTENCE LAYER (Optional)                 │
│  ┌──────────────────────────────────────────────────────────┐      │
│  │          DatabaseManager.java (JDBC)                     │      │
│  │  • createTables()                                        │      │
│  │  • insertFullTimeEmployee()                              │      │
│  │  • insertPartTimeEmployee()                              │      │
│  │  • savePayslip()                                         │      │
│  │  • getAllFullTimeEmployees()                             │      │
│  │  • getAllPartTimeEmployees()                             │      │
│  │  • getEmployeeById()                                     │      │
│  │  • updateFullTimeEmployeeSalary()                        │      │
│  │  • getPayslipHistory()                                   │      │
│  └───────────────────────┬──────────────────────────────────┘      │
└────────────────────────────┼────────────────────────────────────────┘
                             │
                             ▼
               ┌─────────────────────────┐
               │   MySQL Database        │
               │  ─────────────────────  │
               │  • full_time_employees  │
               │  • part_time_employees  │
               │  • payslips             │
               └─────────────────────────┘

```

## Class Diagram

```
                    ┌──────────────────────┐
                    │     <<abstract>>     │
                    │      Employee        │
                    ├──────────────────────┤
                    │ - id: int            │
                    │ - name: String       │
                    │ - department: String │
                    │ - designation: String│
                    │ - joiningDate: Date  │
                    ├──────────────────────┤
                    │ + Employee(...)      │
                    │ + getId(): int       │
                    │ + getName(): String  │
                    │ + calculateSalary()* │
                    │ + displayInfo()      │
                    └──────────┬───────────┘
                               │
                  ┌────────────┴────────────┐
                  │                         │
         ┌────────▼──────────┐    ┌────────▼──────────┐
         │ FullTimeEmployee  │    │ PartTimeEmployee  │
         ├───────────────────┤    ├───────────────────┤
         │ - basicSalary     │    │ - hourlyRate      │
         │ - hra             │    │ - hoursWorked     │
         │ - transportAllow  │    ├───────────────────┤
         │ - medicalAllow    │    │ + PartTimeEmp(..) │
         ├───────────────────┤    │ + getHourlyRate() │
         │ + FullTimeEmp(..) │    │ + getHoursWorked()│
         │ + getBasicSalary()│    │ + setHoursWorked()│
         │ + getHra()        │    │ + calculateSalary│
         │ + calculateSalary │    │ + getSalaryBreak  │
         │ + getSalaryBreak  │    └───────────────────┘
         └───────────────────┘
```

## Data Flow Diagram

```
┌─────────┐         ┌──────────┐         ┌────────────┐
│  User   │────────▶│  Main    │────────▶│  Employee  │
│ Input   │  Menu   │ System   │ Create  │  Objects   │
└─────────┘ Select  └──────────┘  Emp    └─────┬──────┘
                                                │
                                                │
                           ┌────────────────────┘
                           │
                           ▼
                    ┌──────────────┐
                    │  Payroll     │
                    │  System      │
                    └──────┬───────┘
                           │
         ┌─────────────────┼─────────────────┐
         │                 │                 │
         ▼                 ▼                 ▼
   ┌─────────┐      ┌──────────┐     ┌──────────┐
   │Calculate│      │Calculate │     │ Generate │
   │ Gross   │      │   Tax    │     │ Payslip  │
   │ Salary  │      │          │     │          │
   └────┬────┘      └────┬─────┘     └────┬─────┘
        │                │                 │
        └────────────────┼─────────────────┘
                         │
                         ▼
              ┌──────────────────┐
              │   Net Salary     │
              │   Calculation    │
              └─────────┬────────┘
                        │
         ┌──────────────┼──────────────┐
         │              │              │
         ▼              ▼              ▼
  ┌──────────┐   ┌──────────┐   ┌──────────┐
  │ Console  │   │   File   │   │ Database │
  │ Display  │   │  Output  │   │  (Opt)   │
  └──────────┘   └──────────┘   └──────────┘
```

## Workflow Diagram

```
START
  │
  ▼
┌────────────────┐
│ Display Menu   │
└───────┬────────┘
        │
        ▼
┌────────────────┐         ┌────────────────────┐
│ User Selection │────────▶│ Option 1:          │
└───────┬────────┘         │ Add Employee       │
        │                  └────────────────────┘
        │                           │
        │                           ▼
        │                  ┌────────────────────┐
        │                  │ Get employee type  │
        │                  └────────┬───────────┘
        │                           │
        │                           ▼
        │                  ┌────────────────────┐
        │                  │ Input employee     │
        │                  │ details            │
        │                  └────────┬───────────┘
        │                           │
        │                           ▼
        │                  ┌────────────────────┐
        │                  │ Create Employee    │
        │                  │ object             │
        │                  └────────┬───────────┘
        │                           │
        │                           ▼
        │                  ┌────────────────────┐
        │                  │ Add to ArrayList   │
        │                  └──────────┬─────────┘
        │                             │
        ├─────────────────────────────┘
        │
        ▼
┌────────────────────┐
│ Option 3:          │
│ Generate Payslip   │
└────────┬───────────┘
         │
         ▼
┌────────────────────┐
│ Input Employee ID  │
└────────┬───────────┘
         │
         ▼
┌────────────────────┐      NO   ┌────────────────┐
│ Find Employee      │───────────▶│ Show Error     │
└────────┬───────────┘            └────────────────┘
         │ YES
         ▼
┌────────────────────┐
│ Input Month & Year │
└────────┬───────────┘
         │
         ▼
┌────────────────────┐
│ Calculate Gross    │
│ Salary             │
└────────┬───────────┘
         │
         ▼
┌────────────────────┐
│ Calculate Tax      │
│ (Tiered Rates)     │
└────────┬───────────┘
         │
         ▼
┌────────────────────┐
│ Calculate Net      │
│ Salary             │
└────────┬───────────┘
         │
         ▼
┌────────────────────┐
│ Display Payslip    │
│ on Console         │
└────────┬───────────┘
         │
         ▼
┌────────────────────┐
│ Generate File      │
│ (payslip_*.txt)    │
└────────┬───────────┘
         │
         ▼
┌────────────────────┐
│ Show Success Msg   │
└────────┬───────────┘
         │
         ▼
       LOOP BACK TO MENU
```

## Tax Calculation Flow

```
                Employee Gross Salary
                         │
                         ▼
                ┌────────────────────┐
                │  Get Gross Salary  │
                └─────────┬──────────┘
                          │
                          ▼
               ┌──────────────────────┐
               │  Check Salary Range  │
               └──────────┬───────────┘
                          │
        ┌─────────────────┼─────────────────┐
        │                 │                 │
        ▼                 ▼                 ▼
   ┌─────────┐      ┌──────────┐     ┌──────────┐
   │< 50,000 │      │50k - 100k│     │ > 100,000│
   └────┬────┘      └────┬─────┘     └────┬─────┘
        │                │                 │
        ▼                ▼                 ▼
   ┌─────────┐      ┌──────────┐     ┌──────────┐
   │ 5% Tax  │      │ 10% Tax  │     │ 20% Tax  │
   └────┬────┘      └────┬─────┘     └────┬─────┘
        │                │                 │
        └────────────────┼─────────────────┘
                         │
                         ▼
                ┌────────────────────┐
                │ Calculate Tax Amt  │
                └─────────┬──────────┘
                          │
                          ▼
                ┌────────────────────┐
                │ Gross - Tax = Net  │
                └─────────┬──────────┘
                          │
                          ▼
                     Net Salary
```

---

This diagram shows the complete architecture of the Employee Payroll System, including:
- System layers (UI, Business Logic, Data Model, Persistence)
- Class relationships and inheritance
- Data flow through the system
- Workflow for key operations
- Tax calculation logic flow

The system follows a clean architecture with clear separation of concerns and demonstrates professional software design principles.
