import java.util.Scanner;
public class fav_scanner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your favorite subject:");
        String subject = sc.nextLine();
        System.out.println(subject);
        sc.close();
    }
}
