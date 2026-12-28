package hw;


import java.util.Scanner;

// Abstraction
abstract class Hospital {

    abstract void displayDetails();
}

// Parent class
class Person extends Hospital {

    // Encapsulation
    private String name;
    private int age;

    // Constructor
    Person(String n, int a) {
        name = n;
        age = a;
    }

    // Getter methods
    String getName() {
        return name;
    }

    int getAge() {
        return age;
    }

    @Override
    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

// Inheritance
class Doctor extends Person {

    String specialization;

    Doctor(String n, int a, String s) {
        super(n, a);
        specialization = s;
    }

    @Override
    void displayDetails() {
        System.out.println("Doctor Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Specialization: " + specialization);
    }
}

// Inheritance
class Patient extends Person {

    String disease;

    Patient(String n, int a, String d) {
        super(n, a);
        disease = d;
    }

    @Override
    void displayDetails() {
        System.out.println("Patient Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Disease: " + disease);
    }
}

// Main class
public class HospitalManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("--- Enter Doctor Details ---");

        System.out.print("Enter Doctor Name: ");
        String dn = sc.nextLine();

        System.out.print("Enter Doctor Age: ");
        int da = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Specialization: ");
        String sp = sc.nextLine();

        Doctor d = new Doctor(dn, da, sp);

        System.out.println("\n--- Enter Patient Details ---");

        System.out.print("Enter Patient Name: ");
        String pn = sc.nextLine();

        System.out.print("Enter Patient Age: ");
        int pa = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Disease: ");
        String dis = sc.nextLine();

        Patient p = new Patient(pn, pa, dis);

        int choice;

        do {
            System.out.println("\n--- HOSPITAL MANAGEMENT ---");
            System.out.println("1. Display Doctor Details");
            System.out.println("2. Display Patient Details");
            System.out.println("3. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    d.displayDetails();
                    break;

                case 2:
                    p.displayDetails();
                    break;

                case 3:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 3);

        sc.close();
    }
}