package hw;


class Employee {
    String name;
    int employeeId;
    double salary;

    // Parent class constructor
    Employee(String name, int employeeId, double salary) {
        this.name = name;
        this.employeeId = employeeId;
        this.salary = salary;
    }
}

class Manager extends Employee {
    double bonus;

    // Child class constructor
    Manager(String name, int employeeId, double salary, double bonus) {
        super(name, employeeId, salary);
        this.bonus = bonus;
    }

    // Calculate total salary
    double calculateTotalSalary() {
        return salary + bonus;
    }

    // Display employee details
    void displayDetails() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Basic Salary: " + (int)salary);
        System.out.println("Bonus: " + (int)bonus);
        System.out.println("Total Salary: " + (int)calculateTotalSalary());
    }
}

public class EmployeeManager {
    public static void main(String[] args) {

        Manager m = new Manager("Arun", 101, 30000, 5000);

        m.displayDetails();
    }
}