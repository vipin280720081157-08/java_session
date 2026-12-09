public class type_conversion {
    public static void main(String[] args){
        int number = 10;
        double result = number;
        IO.println(result);

        double price = 99.00;
        int amount = (int) price;
        IO.println(amount);
    }
}
