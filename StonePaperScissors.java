
import java.util.Scanner;
import java.util.Random;

public class StonePaperScissors {

    static Scanner sc = new Scanner(System.in);
    static Random random = new Random();

    static int userChoice;
    static int computerChoice;

    // Generate computer choice
    static int getComputerChoice() {
        return random.nextInt(3) + 1;
    }

    // Display choices
    static void displayChoice() {

        String[] choices = {"", "Stone", "Paper", "Scissors"};

        System.out.println("Your choice: " + choices[userChoice]);
        System.out.println("Computer choice: " + choices[computerChoice]);
    }

    // Check winner
    static void checkWinner() {

        if (userChoice == computerChoice) {
            System.out.println("Match Draw!");
        }
        else if ((userChoice == 1 && computerChoice == 3) ||
                 (userChoice == 2 && computerChoice == 1) ||
                 (userChoice == 3 && computerChoice == 2)) {

            System.out.println("You Win!");
        }
        else {
            System.out.println("Computer Wins!");
        }
    }

    // Start game
    static void startGame() {

        System.out.println("1. Stone");
        System.out.println("2. Paper");
        System.out.println("3. Scissors");

        System.out.print("Enter your choice: ");
        userChoice = sc.nextInt();

        if (userChoice < 1 || userChoice > 3) {
            System.out.println("Invalid Choice!");
            return;
        }

        computerChoice = getComputerChoice();

        displayChoice();

        checkWinner();
    }

    public static void main(String[] args) {

        System.out.println("Welcome to Stone Paper Scissors!");

        startGame();

        sc.close();
    }
}
