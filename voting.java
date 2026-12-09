import java.util.Scanner;
public class voting {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        IO.print("Enter your age:");
        int age = sc.nextInt();
        if (age >= 18){
            IO.println("You are Eligible");
            IO.print("Enter your citizenship:");
            String c = sc.next();
            if(c.equals("India")){
                IO.println("Eligible to vote");
            }
            else{
                IO.println("Not Eligible");
            }
        }
        else{
            IO.println("Not Eligible");
        }
    sc.close();
    }
}
