

import java.util.Scanner;
public class exception_throws2{
    static void numbers(int n1, int n2) throws Exception{
        if(n2 == 0){
                throw new Exception("Error: 2nd no is zero");
                
        }
        int n3 = n1/n2;
        System.out.println(n3); 
    
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number1: ");
        int n1 = sc.nextInt();
        System.out.println("Enter number2: ");
        int n2 = sc.nextInt();
        try{
            numbers(n1,n2);
        }
       
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        sc.close();
    }

}

