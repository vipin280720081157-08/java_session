import java.util.Scanner;

class armstrong {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int sum = 0;
        int og = num;
        int temp = num;
        int count = 0;

        if (num < 0) {
            System.out.println("Not an Armstrong number");
        }
        else {
            
            do {
                count++;
                temp /= 10;
            } while (temp != 0);

            while (og != 0) {
                int digit = og % 10;
                sum += (int)Math.pow(digit, count);
                og /= 10;
            }

            if (sum == num) {
                System.out.println(num + " is an Armstrong number");
            }
            else {
                System.out.println(num + " is not an Armstrong number");
            }
        sc.close();
        }
    }
}