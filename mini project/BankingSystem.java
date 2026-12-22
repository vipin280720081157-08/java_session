import java.util.Scanner;
class Bank {
    // Static variable
    static String bankName = "ABC Bank";
    static int totalAccounts = 0;
    // Encapsulation - private variables
    private String name;
    private int accountNumber;
    private double balance;
    // Parameterized constructor
    Bank(String name, int accountNumber, double balance) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;
        totalAccounts++;
    }
    // Getter methods
    public String getName() {
        return name;
    }
    public int getAccountNumber() {
        return accountNumber;
    }
    public double getBalance() {
        return balance;
    }
    // Setter method
    public void setName(String name) {
        this.name = name;
    }
    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Amount deposited: " + amount);
        } else {
            System.out.println("Invalid amount!");
        }
    }
    // Withdraw method
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            System.out.println("Amount withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance!");
        }
    }
    // Display account details
    public void display() {
        System.out.println("\n----- Account Details -----");
        System.out.println("Bank Name: " + bankName);
        System.out.println("Account Holder: " + getName());
        System.out.println("Account Number: " + getAccountNumber());
        System.out.println("Balance: " + getBalance());
    }
    // Static method
    public static void displayBankInfo() {
        System.out.println("\nBank Name: " + bankName);
        System.out.println("Total Accounts: " + totalAccounts);
    }
}
public class BankingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank b1 = new Bank("Shiva", 12345, 5000.0);
        int choice;
        do {
            System.out.println("\n===== BANKING SYSTEM =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Display Balance");
            System.out.println("4. Display Account Details");
            System.out.println("5. Display Bank Information");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter deposit amount: ");
                    double dep = sc.nextDouble();
                    b1.deposit(dep);
                    break;
                case 2:
                    System.out.print("Enter withdrawal amount: ");
                    double wd = sc.nextDouble();
                    b1.withdraw(wd);
                    break;
                case 3:
                    System.out.println("Current Balance: " + b1.getBalance());
                    break;
                case 4:
                    b1.display();
                    break;
                case 5:
                    Bank.displayBankInfo();
                    break;
                case 6:
                    System.out.println("Thank you for using ABC Bank!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 6);
        sc.close();
    }
}