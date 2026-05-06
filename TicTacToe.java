import java.util.Random;
import java.util.Scanner;

public class TicTacToe {

    static char[][] board = new char[3][3];
    static char player1Symbol;
    static char player2Symbol;
    static String currentPlayer;
    static Scanner scanner = new Scanner(System.in);

    public static void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }
    }

    public static void printBoard() {
        System.out.println("-------------");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println();
            System.out.println("-------------");
        }
    }

    public static void toss() {
        Random random = new Random();
        int result = random.nextInt(2); // 0 or 1

        if (result == 0) {
            player1Symbol = 'X';
            player2Symbol = 'O';
            currentPlayer = "Player 1";
        } else {
            player1Symbol = 'O';
            player2Symbol = 'X';
            currentPlayer = "Player 2";
        }

        System.out.println("Toss Result:");
        System.out.println("Player 1 → " + player1Symbol);
        System.out.println("Player 2 → " + player2Symbol);
        System.out.println(currentPlayer + " goes first!\n");
    }

    public static int playerInput() {
        int slot;
        while (true) {
            System.out.print(currentPlayer + ", enter slot number (1-9): ");
            slot = scanner.nextInt();
            if (slot >= 1 && slot <= 9) {
                return slot;
            } else {
                System.out.println("Invalid input! Please enter a number between 1 and 9.");
            }
        }
    }

    public static int getRow(int slot) {
        return (slot - 1) / 3;
    }

    public static int getCol(int slot) {
        return (slot - 1) % 3;
    }

    public static void main(String[] args) {
        System.out.println("Tic-Tac-Toe Game\n");

        initializeBoard();

        toss();

        printBoard();

        int slot = playerInput();
        int row = getRow(slot);
        int col = getCol(slot);
        System.out.println(currentPlayer + " chose slot: " + slot + " → Row: " + row + ", Col: " + col);
    }
}
