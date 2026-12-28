import java.io.*;

public class exception_final1{
    public static void main(String[] args){
        int age  = 15;
        
        try{
            if(age < 18){
                throw new Exception("Not eligible to vote");
                
            }
            System.out.println("Eligible to vote");
           
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        finally{
            System.out.println("Condition checked for the voting process");
        }
        System.out.println("Program completed"); 
    }

}
