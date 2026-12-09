import java.util.Scanner;
public class even_or_odd {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        IO.print("Enter a number:");
        int num = sc.nextInt();
        if (num%2==0){
            IO.println("Even");
        }
        else{
            IO.println("Odd");
        }
    sc.close();
    }

}
