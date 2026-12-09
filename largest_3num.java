import java.util.Scanner;
public class largest_3num {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        IO.print("Enter a number 1 :");
        int num1 = sc.nextInt();
        IO.print("Enter a number 2 :");
        int num2 = sc.nextInt();
        IO.print("Enter a number 3 :");
        int num3 = sc.nextInt();

        if ( num1 > num2){
            if (num1 > num3){
                IO.println("Largest number is "+ num1);
            }
            else{
                IO.println("Largest number is "+ num3);
            }
            
        }
        else{
            if(num2 > num3){
                IO.println("Largest number is "+ num2);
            }
            else{
                IO.println("Largest number is "+ num3);
            }
        }
    sc.close();
    }
}
