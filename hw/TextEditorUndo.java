package hw;
import java.util.*;

public class TextEditorUndo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Vector<String> actions = new Vector<>();
        Stack<String> stack = new Stack<>();

        // Get actions from user
        System.out.print("Enter number of actions: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter action: ");
            String action = sc.nextLine();

            actions.add(action);
            stack.push(action);
        }

        // Display Vector
        System.out.println("\nRecorded Actions: " + actions);

        // Display most recent action
        if (!stack.empty()) {
            System.out.println("Recent Action: " + stack.peek());
        }
        else {
            System.out.println("No actions available.");
        }

        // Undo operation
        if (!stack.empty()) {
            System.out.println("Undo Action: " + stack.pop());
        }
        else {
            System.out.println("Nothing to undo.");
        }

        System.out.println("Stack after undo: " + stack);

        // Add new action
        System.out.print("Enter new action: ");
        String newAction = sc.nextLine();

        stack.push(newAction);

        System.out.println("After push(): " + stack);

        // Search action
        System.out.print("Enter action to search: ");
        String search = sc.nextLine();

        int result = stack.search(search);

        if (result != -1) {
            System.out.println("Action found at position: " + result);
        }
        else {
            System.out.println("Action not found.");
        }

        // Check empty
        if (stack.empty()) {
            System.out.println("Stack is empty.");
        }
        else {
            System.out.println("Stack is not empty.");
        }

        // Final display
        System.out.println("Final Stack: " + stack);
        System.out.println("Original Vector: " + actions);

        sc.close();
    }
}
