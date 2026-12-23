package hw;


class Employee {

    String employeeName;

    Employee(String employeeName) {
        this.employeeName = employeeName;
    }

    void calculateSalary() {
        System.out.println("Calculating salary");
    }
}

class FullTimeEmployee extends Employee {

    double basicSalary;
    double bonus;

    FullTimeEmployee(String employeeName, double basicSalary, double bonus) {
        super(employeeName);
        this.basicSalary = basicSalary;
        this.bonus = bonus;
    }

    @Override
    void calculateSalary() {
        double totalSalary = basicSalary + bonus;

        System.out.println("Employee Name: " + employeeName);
        System.out.println("Employee Type: Full Time");
        System.out.println("Total Salary: " + totalSalary);
    }
}

class PartTimeEmployee extends Employee {

    double hoursWorked;
    double hourlyRate;

    PartTimeEmployee(String employeeName, double hoursWorked, double hourlyRate) {
        super(employeeName);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    void calculateSalary() {
        double totalSalary = hoursWorked * hourlyRate;

        System.out.println("Employee Name: " + employeeName);
        System.out.println("Employee Type: Part Time");
        System.out.println("Total Salary: " + totalSalary);
    }
}

public class EmployeeSalaryCalculationSystem {

    public static void main(String[] args) {

        Employee e;

        e = new FullTimeEmployee("Arun", 30000, 5000);
        e.calculateSalary();

        System.out.println();

        e = new PartTimeEmployee("Priya", 80, 200);
        e.calculateSalary();
    }
}
