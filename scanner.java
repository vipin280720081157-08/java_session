import java.util.Scanner;

public class scanner {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        IO.println("Enter your name:");
        String name = sc.nextLine();
        IO.println("Enter your age:");
        int age = sc.nextInt();
        IO.println("Enter your marks:");
        float marks = sc.nextFloat();

        IO.println(name);
        IO.println(age);
        IO.println(marks);

        sc.close();
    }
}
