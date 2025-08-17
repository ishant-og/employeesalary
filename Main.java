

abstract class Employee {
    private String name;
    private int id;

    public Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public abstract double calculateSalary();
    public String toString() {
        return "Employee Name: " + name + ", ID: " + id +  " , Salary: " + calculateSalary();
    }
}

class FullTimeEmployee extends Employee {
    private double monthlySalary;

    public FullTimeEmployee(String name, int id, double monthlySalary) {
        super(name, id);
        this.monthlySalary = monthlySalary;
    }

    @Override
    public double calculateSalary() {
        return monthlySalary;
    }
}
class PartTimeEmployee extends Employee {
    private double hourlyRate;
    private int hoursWorked;

    public PartTimeEmployee(String name, int id, double hourlyRate, int hoursWorked) {
        super(name, id);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculateSalary() {
        return hourlyRate * hoursWorked;
    }
}
class Intern extends Employee {
    private double stipend;

    public Intern(String name, int id, double stipend) {
        super(name, id);
        this.stipend = stipend;
    }

    @Override
    public double calculateSalary() {
        return stipend;
    }
}




public class Main {
    /**
     * @param args
     */
    public static void main(String[] args) {
        PayrollSystem payrollSystem = new PayrollSystem();

        FullTimeEmployee fullTimeEmployee = new FullTimeEmployee("Mohan", 1, 5000);
        PartTimeEmployee partTimeEmployee = new PartTimeEmployee("Rohan", 2, 20, 100);
        Intern intern = new Intern("Sohan", 3, 1500);

        payrollSystem.addEmployee(fullTimeEmployee);
        payrollSystem.addEmployee(partTimeEmployee);
        payrollSystem.addEmployee(intern);

        System.out.println("Employees in the Payroll System:");
        payrollSystem.displayEmployees();

        payrollSystem.removeEmployee(2); 
        System.out.println("\nAfter removing Rohan:");
        payrollSystem.displayEmployees();
    }
}