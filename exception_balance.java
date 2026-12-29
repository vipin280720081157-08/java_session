import java.util.Scanner;
public class exception_balance{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double balance = 10000;
        double withdrawal = sc.nextDouble();

        try{
            if(withdrawal > balance || withdrawal <= 0){
                throw new Exception("Insufficient balance");
            }
            balance = balance - withdrawal;
            System.out.println("Wihdrawal Amount:" + withdrawal);
            System.out.println("Balance Amount:" + balance);  
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        sc.close();
    }
}
