import java.util.Scanner;

class Main {

    static char[][] board = {
        {'-', '-', '-'},
        {'-', '-', '-'},
        {'-', '-', '-'}
    };

    // Method to display the board
    static void displayBoard() {

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Method to check the winner
    static boolean checkWinner(char player) {

        for (int i = 0; i < 3; i++) {

            // Check rows
            if (board[i][0] == player &&
                board[i][1] == player &&
                board[i][2] == player) {
                return true;
            }

            // Check columns
            if (board[0][i] == player &&
                board[1][i] == player &&
                board[2][i] == player) {
                return true;
            }
        }

        // Check diagonals
        if (board[0][0] == player &&
            board[1][1] == player &&
            board[2][2] == player) {
            return true;
        }

        if (board[0][2] == player &&
            board[1][1] == player &&
            board[2][0] == player) {
            return true;
        }

        return false;
    }

    // Method to change the player
    static char changePlayer(char player) {

        if (player == 'X') {
            return 'O';
        }

        return 'X';
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        char player = 'X';
        int moves = 0;

        displayBoard();

        while (moves < 9) {

            System.out.println("Player " + player);
            System.out.print("Enter row and column: ");

            int row = sc.nextInt();
            int col = sc.nextInt();

            if (row < 0 || row > 2 ||
                col < 0 || col > 2 ||
                board[row][col] != '-') {

                System.out.println("Invalid move!");
                continue;
            }

            board[row][col] = player;
            moves++;

            displayBoard();

            if (checkWinner(player)) {
                System.out.println("Player " + player + " wins!");
                return;
            }

            player = changePlayer(player);
        }

        System.out.println("Game Draw!");
    }
}