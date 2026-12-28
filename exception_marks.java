
import java.util.Scanner;
class InvalidMarksException extends Exception {
    InvalidMarksException(String message) {
        super(message);
    }
}

public class exception_marks{
    static void get_marks(int mark) throws InvalidMarksException{
        if (mark > 100 || mark <= 0){
            throw new InvalidMarksException("Invalid Marks");
        }
        if(mark>=35){
            System.out.println("Passed");
        }else{
            System.out.println("Failed");
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter mark:");
        int m = sc.nextInt();
        try {
            get_marks(m);
        }
        catch (InvalidMarksException e) {
            System.out.println(e.getMessage());
        }
    }
}