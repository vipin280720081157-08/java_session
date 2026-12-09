import java.util.Scanner;
class ElectricBill{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Electricity Units:");
        int units = sc.nextInt();
        double bill;
        if(units<0){
            System.out.println("Invalid Input");
        }
        else if(units<=100){
            bill=units*1.50;
            System.out.println("Your Bill is: "+bill);
        }
        else if(units<=200){
            bill=units*2.5;
            System.out.println("Your Bill is: "+bill);
        }
        else if(units<=300){
            bill=units*4;
            System.out.println("Your Bill is: "+bill);
        }
        else{
            bill=units*5;
            System.out.println("Your Bill is: "+bill);
        }
        
    sc.close();  
    }
}
