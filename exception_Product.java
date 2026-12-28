import java.util.Scanner;

public class exception_Product {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter product quantity: ");
        int quantity = sc.nextInt();

        try {
            if (quantity <= 0) {
                throw new IllegalArgumentException(
                    "Quantity must be greater than 0"
                );
            }

            int price = 100;
            int totalPrice = quantity * price;

            System.out.println("Product quantity: " + quantity);
            System.out.println("Price per product: Rs. " + price);
            System.out.println("Total price: Rs. " + totalPrice);

        } catch (IllegalArgumentException e) {
            System.out.println("Exception: " + e.getMessage());
        }

        sc.close();
    }
}

