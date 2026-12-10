import java.util.Scanner;
class atm{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your Choice:");
        int choice = sc.nextInt();
        switch(choice){
            case 1:
                System.out.println("");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("");
                break;

            default:
                System.out.println("Invalid Input");
        }
    sc.close();
    }
    
}
