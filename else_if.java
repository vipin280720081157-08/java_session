import java.util.Scanner;
public class else_if {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        IO.print("Enter your mark");
        int mark = sc.nextInt();

        if (mark >= 90 && mark <=100){
            IO.println("Grade A");
        }
        else if (mark >= 80){
            IO.println("Grade B");
        }
        else{
            IO.println("Fail");
        }
    sc.close();
    }
}
