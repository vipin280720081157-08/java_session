import java.util.Scanner;

class Employee {
    String name;
    int salary;

    void getDetails(Scanner sc) {
        System.out.print("Enter employee name: ");
        name = sc.next();

        System.out.print("Enter basic salary: ");
        salary = sc.nextInt();
    }

    void display() {
        System.out.println("Employee Name: " + name);
        System.out.println("Basic Salary: " + salary);
    }
}

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Employee e1 = new Employee();
        Employee e2 = new Employee();
        Employee e3 = new Employee();
        System.out.println("Enter Employee 1 Details:");
        e1.getDetails(sc);
        System.out.println("Enter Employee 2 Details:");
        e2.getDetails(sc);
        System.out.println("Enter Employee 3 Details:");
        e3.getDetails(sc);

        Employee highest = e1;

        if (e2.salary > highest.salary) {
            highest = e2;
        }

        if (e3.salary > highest.salary) {
            highest = e3;
        }

        System.out.println("\nHighest Salary Employee:");
        highest.display();
    }
}
