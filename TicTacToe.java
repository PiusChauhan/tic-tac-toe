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

    public static boolean isValidMove(int row, int col) {
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            System.out.println("Move out of bounds! Row and column must be between 0 and 2.");
            return false;
        }
        if (board[row][col] != '-') {
            System.out.println("Cell already occupied! Choose a different slot.");
            return false;
        }
        return true;
    }

    public static void placeMove(int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    public static char getCurrentSymbol() {
        if (currentPlayer.equals("Player 1")) {
            return player1Symbol;
        } else {
            return player2Symbol;
        }
    }

    public static void computerMove() {
        Random random = new Random();
        int slot, row, col;
        while (true) {
            slot = random.nextInt(9) + 1; // 1 to 9
            row = getRow(slot);
            col = getCol(slot);
            if (isValidMove(row, col)) {
                placeMove(row, col, getCurrentSymbol());
                System.out.println("Computer (" + currentPlayer + ") placed '" + getCurrentSymbol() + "' at slot " + slot + "\n");
                printBoard();
                break;
            }
        }
    }

    public static void switchPlayer() {
        if (currentPlayer.equals("Player 1")) {
            currentPlayer = "Player 2";
        } else {
            currentPlayer = "Player 1";
        }
    }

    static boolean gameOver = false;
    static boolean isDraw = false;
    static boolean isHumanTurn = true;

    public static boolean checkRow(char symbol, int row) {
        for (int j = 0; j < 3; j++) {
            if (board[row][j] != symbol) return false;
        }
        return true;
    }

    public static boolean checkCol(char symbol, int col) {
        for (int i = 0; i < 3; i++) {
            if (board[i][col] != symbol) return false;
        }
        return true;
    }

    public static boolean checkDiagonal(char symbol) {
        boolean mainDiag = true;
        boolean antiDiag = true;
        for (int i = 0; i < 3; i++) {
            if (board[i][i] != symbol) mainDiag = false;
            if (board[i][2 - i] != symbol) antiDiag = false;
        }
        return mainDiag || antiDiag;
    }

    public static boolean checkWin() {
        char symbol = getCurrentSymbol();

        // Check all rows using loop
        for (int i = 0; i < 3; i++) {
            if (checkRow(symbol, i)) {
                System.out.println(">> Win detected on Row " + (i + 1) + "!");
                return true;
            }
        }

        // Check all columns using loop
        for (int j = 0; j < 3; j++) {
            if (checkCol(symbol, j)) {
                System.out.println(">> Win detected on Column " + (j + 1) + "!");
                return true;
            }
        }

        // Check diagonals using loop
        if (checkDiagonal(symbol)) {
            System.out.println(">> Win detected on Diagonal!");
            return true;
        }

        return false;
    }

    public static int countFilledCells() {
        int filledCount = 0;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] != '-') {
                    filledCount++;
                }
            }
        }
        return filledCount;
    }

    public static boolean checkDraw() {
        boolean isFull = true;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == '-') {
                    isFull = false;
                    break;
                }
            }
            if (!isFull) break;
        }

        if (isFull) {
            System.out.println(">> All " + countFilledCells() + " cells filled. No winner!");
        }

        return isFull;
    }

    public static void main(String[] args) {
        System.out.println("Tic-Tac-Toe Game\n");

        initializeBoard();

        toss();

        // Determine if human goes first
        isHumanTurn = currentPlayer.equals("Player 1");

        printBoard();

        while (!gameOver && !isDraw) {
            if (isHumanTurn) {
                // Human move
                while (true) {
                    int slot = playerInput();
                    int row = getRow(slot);
                    int col = getCol(slot);

                    if (isValidMove(row, col)) {
                        placeMove(row, col, getCurrentSymbol());
                        System.out.println(currentPlayer + " placed '" + getCurrentSymbol() + "' at slot " + slot + "\n");
                        printBoard();
                        break;
                    }
                }
            } else {
                // Computer move
                computerMove();
            }

            // Check win
            if (checkWin()) {
                gameOver = true;
                System.out.println(currentPlayer + " wins!");
                break;
            }

            // Check draw
            if (checkDraw()) {
                isDraw = true;
                System.out.println("It's a draw!");
                break;
            }

            // Switch turn
            switchPlayer();
            isHumanTurn = !isHumanTurn;
        }
    }
}
