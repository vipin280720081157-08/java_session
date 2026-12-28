import java.util.Scanner;

public class exception_employee {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter Employee Name: ");
            String name = sc.nextLine();

            if (name.isEmpty()) {
                throw new Exception("Invalid Employee Name!");
            }



            
            System.out.print("Enter Employee ID: ");
            int id = Integer.parseInt(sc.nextLine());

            if (id <= 0) {
                throw new Exception("Invalid Employee ID!");
            }

            try {
                System.out.print("Enter Basic Salary: ");
                double basic = Double.parseDouble(sc.nextLine());

                System.out.print("Enter Bonus: ");
                double bonus = Double.parseDouble(sc.nextLine());

                if (basic < 0 || bonus < 0) {
                    throw new Exception("Salary and Bonus cannot be negative!");
                }
                double finalSalary = basic + bonus;

                System.out.println("\nEmployee Details");
                System.out.println("Name: " + name);
                System.out.println("Employee ID: " + id);
                System.out.println("Basic Salary: " + basic);
                System.out.println("Bonus: " + bonus);
                System.out.println("Final Salary: " + finalSalary);

            } catch (NumberFormatException e) {
                System.out.println("Inner Catch: Invalid numeric input!");
            } catch (Exception e) {
                System.out.println("Inner Catch: " + e.getMessage());
            }

        } catch (Exception e) {
            System.out.println("Outer Catch: Invalid employee details!");
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}

