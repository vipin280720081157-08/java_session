package hw;


class Vehicle {
    String brand;
    int speed;

    // Parent class constructor
    Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    // Parent class method
    void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed);
    }
}

// First child class
class Car extends Vehicle {
    int numberOfDoors;

    Car(String brand, int speed, int numberOfDoors) {
        super(brand, speed);
        this.numberOfDoors = numberOfDoors;
    }

    // Method overriding
    @Override
    void displayDetails() {
        System.out.println("Car Details:");
        super.displayDetails();
        System.out.println("Number of Doors: " + numberOfDoors);
    }
}

// Second child class
class Bike extends Vehicle {
    String bikeType;

    Bike(String brand, int speed, String bikeType) {
        super(brand, speed);
        this.bikeType = bikeType;
    }

    // Method overriding
    @Override
    void displayDetails() {
        System.out.println("Bike Details:");
        super.displayDetails();
        System.out.println("Bike Type: " + bikeType);
    }
}

public class VehicleInheritance {
    public static void main(String[] args) {

        Car c = new Car("Toyota", 180, 4);
        Bike b = new Bike("Yamaha", 120, "Sports");

        c.displayDetails();

        System.out.println();

        b.displayDetails();
    }
}