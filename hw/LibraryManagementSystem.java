package hw;


import java.util.Scanner;

// Abstraction
abstract class Library {

    abstract void displayDetails();
}

// Parent class
class Book extends Library {

    // Encapsulation
    private String bookName;
    private String author;
    private boolean isAvailable;

    // Constructor
    Book(String b, String a) {
        bookName = b;
        author = a;
        isAvailable = true;
    }

    // Getter methods
    String getBookName() {
        return bookName;
    }

    boolean getAvailability() {
        return isAvailable;
    }

    // Borrow book
    void borrowBook() {
        if (isAvailable) {
            isAvailable = false;
            System.out.println("Book borrowed successfully");
        } else {
            System.out.println("Book is not available");
        }
    }

    // Return book
    void returnBook() {
        isAvailable = true;
        System.out.println("Book returned successfully");
    }

    // Polymorphism - Method overriding
    @Override
    void displayDetails() {
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + author);
        System.out.println("Available: " + isAvailable);
    }
}

// Inheritance
class Student extends Book {

    String studentName;

    // Constructor
    Student(String name, String book, String author) {
        super(book, author);
        studentName = name;
    }

    void displayStudent() {
        System.out.println("Student Name: " + studentName);
    }
}

// Main class
public class LibraryManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Book Name: ");
        String book = sc.nextLine();

        System.out.print("Enter Author Name: ");
        String author = sc.nextLine();

        Student s = new Student(name, book, author);

        int choice;

        do {
            System.out.println("\n--- LIBRARY MANAGEMENT ---");
            System.out.println("1. Display Details");
            System.out.println("2. Borrow Book");
            System.out.println("3. Return Book");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    s.displayStudent();
                    s.displayDetails();
                    break;

                case 2:
                    s.borrowBook();
                    break;

                case 3:
                    s.returnBook();
                    break;

                case 4:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 4);
        sc.close();
    }
}