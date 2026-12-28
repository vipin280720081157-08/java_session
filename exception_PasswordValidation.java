
import java.util.Scanner;

public class exception_PasswordValidation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter password: ");
            String password = sc.nextLine();

            if (password.length() < 8) {
                throw new IllegalArgumentException(
                    "Password must contain at least 8 charaters"
                );
            }

            System.out.println("Password accepted");
        }
        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
