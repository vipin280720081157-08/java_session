class Calculator {

    static void add(int a, int b) {
        System.out.println(a + b);
    }

    static void subtract(int a, int b) {
        System.out.println(b-a);
    }

    static void multiply(int a, int b) {
        System.out.println(a * b);
    }

    static void divide(int a, int b) {
       System.out.println(b/a);
    }

    public static void main(String[] args) {
        Calculator.add(10,20);
        Calculator.subtract(30,20);
    }
}