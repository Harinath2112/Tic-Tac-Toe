import java.util.Scanner;
public class TicTacToe {
    private static final int SIZE = 3;
    private static char[][] board = new char[SIZE][SIZE];
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Welcome to Tic Tac Toe!");
        String[] players = new String[2];
        System.out.print("Enter name for Player 1 (X): ");
        players[0] = scanner.nextLine();
        System.out.print("Enter name for Player 2 (O): ");
        players[1] = scanner.nextLine();

        boolean playAgain;
        do {
            initializeBoard();
            String winner = playGame(players);
            if (winner != null) {
                System.out.println("Congratulations " + winner + "! You have won the game!");
            } else {
                System.out.println("It's a draw! Well played, " + players[0] + " and " + players[1] + "!");
            }
            System.out.print("Play again? (y/n): ");
            playAgain = scanner.nextLine().equalsIgnoreCase("y");
        } while (playAgain);
        System.out.println("Thanks for playing, " + players[0] + " and " + players[1] + "!");
    }

    private static void initializeBoard() {
        for (int i = 0; i < SIZE; i++)
            for (int j = 0; j < SIZE; j++)
                board[i][j] = ' ';
    }

    private static void printBoard() {
        System.out.println("  0   1   2");
        for (int i = 0; i < SIZE; i++) {
            System.out.print(i);
            for (int j = 0; j < SIZE; j++) {
                System.out.print(" " + board[i][j]);
                if (j < SIZE - 1) System.out.print(" |");
            }
            System.out.println();
            if (i < SIZE - 1) System.out.println(" ---+---+---");
        }
    }

    // Returns winner name or null (for draw)
    private static String playGame(String[] players) {
        char currentPlayerSymbol = 'X';
        int currentPlayer = 0;
        int moves = 0;

        while (moves < SIZE * SIZE) {
            printBoard();
            System.out.println(players[currentPlayer] + "'s turn (" + currentPlayerSymbol + "):");

            int row, col;
            while (true) {
                System.out.print("Enter row and column: ");
                String input = scanner.nextLine();
                String[] tokens = input.split("\\s+");
                if (tokens.length == 2) {
                    try {
                        row = Integer.parseInt(tokens[0]);
                        col = Integer.parseInt(tokens[1]);
                        if (isValidMove(row, col)) break;
                    } catch (NumberFormatException ignored) {}
                }
                System.out.println("Invalid move! Please try again.");
            }

            board[row][col] = currentPlayerSymbol;
            moves++;

            if (hasWinner(row, col, currentPlayerSymbol)) {
                printBoard();
                return players[currentPlayer];
            }

            currentPlayer = 1 - currentPlayer;
            currentPlayerSymbol = (currentPlayerSymbol == 'X') ? 'O' : 'X';
        }
        printBoard();
        return null; // Draw
    }

    private static boolean isValidMove(int row, int col) {
        return row >= 0 && row < SIZE && col >= 0 && col < SIZE && board[row][col] == ' ';
    }

    private static boolean hasWinner(int row, int col, char player) {
        return (board[row][0] == player && board[row][1] == player && board[row][2] == player) ||
               (board[0][col] == player && board[1][col] == player && board[2][col] == player) ||
               (row == col && board[0][0] == player && board[1][1] == player && board[2][2] == player) ||
               (row + col == 2 && board[0][2] == player && board[1][1] == player && board[2][0] == player);
    }
}
