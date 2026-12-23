import java.util.Scanner;
public class sumofdigits {
    static int sumd(int n){
        if (n==0){
            return 0;
        }
        return (n%10) + sumd(n/10);
    }
    public static void main(String[] args){
        IO.print("Enter a number:");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int r = sumd(n);
        IO.println(r);
        sc.close();
    }
}
