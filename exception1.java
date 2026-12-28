import java.io.*;
public class exception1 {
   public static void main(String[] args){
    int a = 10;
    int b = 0;
    int [] arr = { 1 ,2 , 3, 4 , 5};
    try{
        int c = a/b;
        IO.println(c);
        IO.println(arr[6]);
    }
    catch(ArithmeticException e){
        IO.println("error");
    }
    catch(ArrayIndexOutOfBoundsException e){
        IO.println("index error");
    }
    
   }
}
