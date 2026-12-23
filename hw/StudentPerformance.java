package hw;


class Person {
    String name;
    int age;

    // Parent class constructor
    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

class Student extends Person {
    int rollNumber;
    int mark1, mark2, mark3;

    // Child class constructor
    Student(String name, int age, int rollNumber,
            int mark1, int mark2, int mark3) {

        super(name, age);

        this.rollNumber = rollNumber;
        this.mark1 = mark1;
        this.mark2 = mark2;
        this.mark3 = mark3;
    }

    // Calculate total marks
    int calculateTotal() {
        return mark1 + mark2 + mark3;
    }

    // Calculate average
    double calculateAverage() {
        return calculateTotal() / 3.0;
    }

    // Calculate grade
    String calculateGrade() {
        double average = calculateAverage();

        if (average >= 90) {
            return "A";
        }
        else if (average >= 75) {
            return "B";
        }
        else if (average >= 50) {
            return "C";
        }
        else {
            return "Fail";
        }
    }

    // Method overriding
    void displayDetails() {
        System.out.println("Student Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Total Marks: " + calculateTotal());

        System.out.printf("Average: %.2f%n", calculateAverage());

        System.out.println("Grade: " + calculateGrade());
    }
}

public class StudentPerformance {
    public static void main(String[] args) {

        Student s = new Student(
            "Kumar", 20, 101, 90, 85, 95
        );

        s.displayDetails();
    }
}