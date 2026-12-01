// Board.java — board, display, win/draw rules.
// Virakboth writes: createBoard, printBoard, dropDisc, isColumnFull, isBoardFull.
// Mongkul writes:   run, checkWin, isDraw.
// BONUS: Virakboth -> undoLastMove;  Mongkul -> WIN_LENGTH + chooseBoardSize.
import java.util.Scanner;

public class Board {

    // Shared values, used by the other files as Board.ROWS, Board.P1, ...
    static int ROWS = 6;
    static int COLS = 7;
    static char EMPTY = '.';
    static char P1 = 'X';
    static char P2 = 'O';   // player 2 or the computer

    // VIRAKBOTH: board and display

    // Creates a ROWS x COLS board filled with EMPTY. (Written by Virakboth)
    public static char[][] createBoard() {
        char[][] board = new char[ROWS][COLS];
        for(int i = 0; i<ROWS; i++){
            for(int j = 0; j<COLS; j++){
                board[i][j] = EMPTY;
            }
        }
        return board;
    }

    // Prints the board with column numbers 1..COLS on top. (Written by Virakboth)
    public static void printBoard(char[][] b) {
        for(int i = 1; i<=COLS; i++){
            System.out.print(" " + i + " ");
        }
        System.out.println();
        for(int i = 0; i<ROWS; i++){
            for(int j = 0; j<COLS; j++){
                System.out.print("[" + b[i][j] + "]");
            }
            System.out.println();
        }
    }

    // Drops disc p into column col; returns the row (1 = bottom) or -1 if full. (Written by Virakboth)
    public static int dropDisc(char[][] b, int col, char p) {
        int j = col;
        for(int i = ROWS-1; i>=0; i--){
            if(b[i][j] == EMPTY){
                b[i][j] = p;
                return i+1;
            }
        }
        return -1;
    }

    // True if column col has no empty cell left. (Written by Virakboth)
    public static boolean isColumnFull(char[][] b, int col) {
        int j = col;
        for(int i = ROWS-1; i>=0; i--){
            if(b[i][j] == EMPTY){
                return false;
            }
        }
        return true;
    }

    // True if every column is full. (Written by Virakboth)
    public static boolean isBoardFull(char[][] b) {
        for(int i = 0; i<ROWS; i++){
            for(int j = 0; j<COLS; j++){
                if(b[i][j] == EMPTY){
                return false;
                }
            }
        }
        return true;
    }

    // BONUS (Virakboth): remove the top disc of column col; return its row or -1 if empty. (Written by Virakboth)
    static int undoLastMove(char[][] b, int col) {
        int j = col;
        for(int i = 0; i<=ROWS-1; i++){
            if(b[i][j] != EMPTY){
                b[i][j] = EMPTY;
                return i+1;
            }
        }
        return -1;
    }

    // MONGKUL: win and draw detection

    // How many in a row wins. (Written by Mongkul)
    static int WIN_LENGTH = 4;


    // BONUS (Mongkul): ask for ROWS, COLS, WIN_LENGTH before the game. (Written by Mongkul)
    static void chooseBoardSize(Scanner sc) {

        while (true) {

            System.out.print("Enter number of rows (2-12): ");
            String rowsInput = sc.nextLine();

            boolean rowsDigits = rowsInput.length() > 0 && rowsInput.length() <= 2;

            for (int i = 0; i < rowsInput.length(); i++) {
                if (!Character.isDigit(rowsInput.charAt(i))) {
                    rowsDigits = false;
                    break;
                }
            }

            if (!rowsDigits || rowsInput.length() == 0) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            int newRows = Integer.parseInt(rowsInput);

            if (newRows < 2 || newRows > 12) {
                System.out.println("Rows must be between 2 and 12.");
                continue;
            }


            System.out.print("Enter number of columns (2-20): ");
            String colsInput = sc.nextLine();

            boolean colsDigits = colsInput.length() > 0 && colsInput.length() <= 2;

            for (int i = 0; i < colsInput.length(); i++) {
                if (!Character.isDigit(colsInput.charAt(i))) {
                    colsDigits = false;
                    break;
                }
            }

            if (!colsDigits || colsInput.length() == 0) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            int newCols = Integer.parseInt(colsInput);

            if (newCols < 2 || newCols > 20) {
                System.out.println("Columns must be between 2 and 20.");
                continue;
            }


            System.out.print("Enter winning length (2-" +
                    Math.max(newRows, newCols) + "): ");

            String winInput = sc.nextLine();

            boolean winDigits = winInput.length() > 0 && winInput.length() <= 2;

            for (int i = 0; i < winInput.length(); i++) {
                if (!Character.isDigit(winInput.charAt(i))) {
                    winDigits = false;
                    break;
                }
            }

            if (!winDigits || winInput.length() == 0) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            int newWinLength = Integer.parseInt(winInput);

            if (newWinLength < 2 ||
                    newWinLength > Math.max(newRows, newCols)) {

                System.out.println(
                        "Winning length must be between 2 and " +
                        Math.max(newRows, newCols) + ".");

                continue;
            }


            // Only change the shared values AFTER everything is valid.
            ROWS = newRows;
            COLS = newCols;
            WIN_LENGTH = newWinLength;

            System.out.println();
            System.out.println("Board size set successfully!");
            System.out.println("Rows: " + ROWS);
            System.out.println("Columns: " + COLS);
            System.out.println("Winning length: " + WIN_LENGTH);

            return;
        }
    }


    // Counts discs of p from (r,c) in direction (dr,dc). (Written by Mongkul)
    public static int run(
            char[][] b,
            int r,
            int c,
            int dr,
            int dc,
            char p) {

        int count = 0;

        while (
                r >= 0 &&
                r < b.length &&
                c >= 0 &&
                c < b[0].length &&
                b[r][c] == p
        ) {
            count++;

            r += dr;
            c += dc;
        }

        return count;
    }


    // True if p has WIN_LENGTH in a row. (Written by Mongkul)
    public static boolean checkWin(char[][] b, char p) {

        int[][] dirs = {
                {0, 1},   // horizontal
                {1, 0},   // vertical
                {1, 1},   // diagonal down-right
                {1, -1}   // diagonal down-left
        };

        for (int r = 0; r < b.length; r++) {

            for (int c = 0; c < b[0].length; c++) {

                for (int[] d : dirs) {

                    if (run(
                            b,
                            r,
                            c,
                            d[0],
                            d[1],
                            p
                    ) >= WIN_LENGTH) {

                        return true;
                    }
                }
            }
        }

        return false;
    }


    // True if the board is full and nobody has won. (Written by Mongkul)
    public static boolean isDraw(char[][] b) {

        // If someone already won, it is not a draw.
        if (checkWin(b, P1) || checkWin(b, P2)) {
            return false;
        }

        // Look for an empty cell.
        for (int r = 0; r < b.length; r++) {

            for (int c = 0; c < b[0].length; c++) {

                if (b[r][c] == EMPTY) {
                    return false;
                }
            }
        }

        return true;
    }
    // TEST: run this file alone with  java Board
    // to prove a disc lands. (Written by Virakboth)
    public static void main(String[] args) {
        // (Virakboth): createBoard(), printBoard, dropDisc, printBoard again.
        char b[][] = createBoard();
        printBoard(b);
        System.out.println(dropDisc(b, 3, P1));
        printBoard(b);
        System.out.println(dropDisc(b, 2, P1));
        System.out.println(dropDisc(b, 2, P1));
        System.out.println(dropDisc(b, 1, P1));
        System.out.println(dropDisc(b, 3, P1));
        printBoard(b);
        undoLastMove(b, 2);
        printBoard(b);
        System.out.println(dropDisc(b, 2, P1));
        System.out.println(dropDisc(b, 2, P1));
        undoLastMove(b, 2);
        printBoard(b);
    }
}
