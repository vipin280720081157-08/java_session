import java.util.Scanner;
public class menu_card {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int choice;
        do{
            System.out.println("--Menu--");
            System.out.println("1.Home");
            System.out.println("2.Profile");
            System.out.println("3.Settings");
            System.out.println("4.Exit");
            
            choice = sc.nextInt();

        }while(choice != 0);
        IO.println("Program Exited");
        sc.close();

    }
}
