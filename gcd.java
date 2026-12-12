public class gcd {
    public static void main(String[] args) {

        int a = 12;
        int b = 18;

        int gcd = Math.min(a, b);

        while (a % gcd != 0 || b % gcd != 0) {
            gcd--;
        }

        System.out.println(gcd);
    }
}