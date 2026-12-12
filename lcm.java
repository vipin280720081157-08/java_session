public class lcm {
    public static void main(String[] args) {

        int a = 4;
        int b = 6;

        int lcm = Math.max(a, b);

        while (lcm % a != 0 || lcm % b != 0) {
            lcm++;
        }

        System.out.println(lcm);
    }
}