package hw;
import java.util.*;

public class CustomerQueue {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        LinkedList<String> queue = new LinkedList<>();

        queue.add("Arun");
        queue.add("Banu");
        queue.add("Charan");
        queue.add("Divya");

        System.out.println("Initial Queue: " + queue);

        // Add customer at beginning
        System.out.print("Enter customer at beginning: ");
        String first = sc.nextLine();

        queue.addFirst(first);

        System.out.println("After addFirst(): " + queue);

        // Add customer at end
        System.out.print("Enter customer at end: ");
        String last = sc.nextLine();

        queue.addLast(last);

        System.out.println("After addLast(): " + queue);

        // Display first and last
        System.out.println("First Customer: " + queue.peekFirst());
        System.out.println("Last Customer: " + queue.peekLast());

        // Serve next customer
        String served = queue.poll();

        if (served != null) {
            System.out.println("Served Customer: " + served);
        }
        else {
            System.out.println("Queue is empty.");
        }

        System.out.println("After poll(): " + queue);

        // Remove last customer
        if (!queue.isEmpty()) {
            System.out.println("Removed Last: " + queue.removeLast());
        }
        else {
            System.out.println("Queue is empty.");
        }

        System.out.println("After removeLast(): " + queue);

        // Search customer
        System.out.print("Enter customer to search: ");
        String search = sc.nextLine();

        if (queue.contains(search)) {
            System.out.println("Customer found.");
        }
        else {
            System.out.println("Customer not found.");
        }

        // Final queue
        System.out.println("Remaining Customers: " + queue);

        if (queue.isEmpty()) {
            System.out.println("Queue is empty.");
        }
        else {
            System.out.println("Queue is not empty.");
        }

        sc.close();
    }
}
