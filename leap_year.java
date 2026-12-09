import java.util.Scanner;
public class leap_year {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a year:");
        int year = sc.nextInt();
        if (year%4 == 0){
            IO.println("Leap Year");
        }
        else{
            IO.println("Not Leap year");
        }
    sc.close();
    }
}
