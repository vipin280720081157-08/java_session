import java.util.Scanner;
class scanner{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Purchase Amnt:");
        int amnt = sc.nextInt();
        System.out.println("Enter Membership:");
        String membership = sc.next();
        if (amnt>=5000){
            if(membership.equals("Premium")){
                System.out.println("You got 20% Discount!!");
                double discount=0.20;
                double dis_amnt=amnt*discount;
                double final_amnt = amnt-dis_amnt;
                System.out.println("Amnt after 20% discount: "+final_amnt);

            }
            else{
                System.out.println("You got 10% Discount!!");
                double discount=0.10;
                double dis_amnt=amnt*discount;
                double final_amnt = amnt-dis_amnt;
                System.out.println("FinalAmnt after 10% discount: "+final_amnt);

            }
        }
        else{
            if (amnt>2000){
                System.out.println("You got 5% Discount!!");
                double discount=0.05;
                double dis_amnt=amnt*discount;
                double final_amnt = amnt-dis_amnt;
                System.out.println("FinalAmnt after 5% discount: "+final_amnt);


            }
            else{
                System.out.println("Sorry You have no discount");
                double final_amnt = amnt;
                System.out.println("FinalAmnt: "+final_amnt);
            }
        sc.close();
        }
    }
}