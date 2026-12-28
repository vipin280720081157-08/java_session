import java.io.*;
public class exception2{
    public static void main(String[] args){
        int totalamount= 5000;
        int quantity = 0;
        
        try{
            System.out.println("Order process started");
            try{
                int priceperitem = totalamount / quantity;
                System.out.println("Price for item:" + priceperitem);
            }
            catch(ArithmeticException e){
                System.out.println("Error: Quantity cannot be zero");
            }
            System.out.println("Order details checked");
            int[] orderids = {101, 102,103};
            System.out.println("orderid:" + orderids[5]);
           
        }
        catch(Exception e){
            System.out.println("Error: unable  to process the order");
        }
        System.out.println("Completed");
    }
}
