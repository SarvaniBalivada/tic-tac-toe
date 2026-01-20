/*
 * ---------------------------------------------------------
 * Tic Tac Toe Game (Command Line Based)
 * ---------------------------------------------------------
 * Description:
 * This is a two-player Tic Tac Toe game developed in Java.
 * Players take turns placing 'X' and 'O' on a 3x3 grid.
 *
 * How to Play:
 * - Player X goes first.
 * - Enter your move using row and column numbers.
 * - Rows and columns are numbered from 0 to 2.
 * - Example input: 1 2 (row 1, column 2)
 *
 * Rules:
 * - A player wins if they place three symbols in a row,
 *   column, or diagonal.
 * - If all cells are filled and no one wins, the game is a draw.
 *
 * ---------------------------------------------------------
 */

import java.util.Scanner;

class Main {

    static char[][] board = new char[3][3];
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        boolean playAgain;

        do {
            initializeBoard();
            playGame();
            playAgain = askReplay();
        } while (playAgain);

        System.out.println("Thanks for playing!");
    }

    // Initialize board with empty cells
    static void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }
    }

    // Main game logic
    static void playGame() {
        char currentPlayer = 'X';
        boolean gameEnded = false;

        while (!gameEnded) {
            displayBoard();
            playerMove(currentPlayer);

            if (checkWinner(currentPlayer)) {
                displayBoard();
                System.out.println("Player " + currentPlayer + " wins!");
                gameEnded = true;
            } else if (isDraw()) {
                displayBoard();
                System.out.println(" It's a draw!");
                gameEnded = true;
            } else {
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
        }
    }

    // Display the board
    static void displayBoard() {
    int n = 3;

    // Column numbers
    System.out.print("    ");
    for (int i = 0; i < n; i++) {
        System.out.print(i + "     ");
    }
    System.out.println();

    for (int i = 0; i < n; i++) {

        // Top border of row
        System.out.print("    ");
        for (int j = 0; j < n; j++) {
            System.out.print("+-----");
        }
        System.out.println("+");

        // Row content
        System.out.print(i + "   ");
        for (int j = 0; j < n; j++) {
            System.out.print("|  " + board[i][j] + "  ");
        }
        System.out.println("|");
    }

    // Bottom border
    System.out.print("    ");
    for (int j = 0; j < n; j++) {
        System.out.print("+-----");
    }
    System.out.println("+");
}


    // Take player input
    static void playerMove(char player) {
        int row, col;

        while (true) {
            System.out.print("Player " + player + ", enter row and column: ");
            row = sc.nextInt();
            col = sc.nextInt();

            if (row >= 0 && row < 3 && col >= 0 && col < 3) {
                if (board[row][col] == ' ') {
                    board[row][col] = player;
                    break;
                } else {
                    System.out.println(" Cell already occupied. Try again.");
                }
            } else {
                System.out.println("Invalid input. Enter values between 0 and 2.");
            }
        }
    }

    // Check winner
    static boolean checkWinner(char player) {
        // Rows & Columns
        for (int i = 0; i < 3; i++) {
            if ((board[i][0] == player && board[i][1] == player && board[i][2] == player) ||
                (board[0][i] == player && board[1][i] == player && board[2][i] == player)) {
                return true;
            }
        }

        // Diagonals
        if ((board[0][0] == player && board[1][1] == player && board[2][2] == player) ||
            (board[0][2] == player && board[1][1] == player && board[2][0] == player)) {
            return true;
        }

        return false;
    }

    // Check draw
    static boolean isDraw() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }

    // Replay option
    static boolean askReplay() {
        System.out.print("Do you want to play again? (yes/no): ");
        String choice = sc.next();
        return choice.equalsIgnoreCase("yes");
    }
}
