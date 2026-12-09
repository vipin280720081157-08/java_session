import java.util.Scanner ;
public class purchase {
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter purchase amount:");
        int amount = sc.nextInt();
        System.out.print("Enter membership:");
        String mem = sc.next();
        if ( amount > 5000){
            if( mem.equals("Premium")){
                double dis = 0.20;
                double dis_amount = amount * dis_amount ;
                double final_amount = amount - dis_amount  ;
                IO.println(final_amount);
            }
            else {
                
            }
        }
    sc.close();
    }
}
