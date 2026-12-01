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

    // BONUS (Mongkul): asks for ROWS, COLS, WIN_LENGTH before the game starts. (Written by Mongkul)
    static void chooseBoardSize(Scanner sc) {
        // TODO (Mongkul): read ROWS (2-12), COLS (2-20), WIN_LENGTH (2..max(ROWS,COLS))
        // with a while(true) + digit loop (same style as ConnectFour.readColumn).
        // Set ROWS/COLS/WIN_LENGTH only after all three are valid.
    }

    // Counts discs of p from (r,c) in direction (dr,dc). (Written by Mongkul)
    public static int run(char[][] b, int r, int c, int dr, int dc, char p) {
        int count = 0;
        while (r >= 0 && r < b.length && c >= 0 && c < b[0].length && b[r][c] == p) {
            count++;
            r += dr;
            c += dc;
        }
        return count;
    }

    // True if p has WIN_LENGTH in a row across, down or diagonally. (Written by Mongkul)
    public static boolean checkWin(char[][] b, char p) {
        int[][] dirs = {{0, 1}, {1, 0}, {1, 1}, {1, -1}};
        for (int r = 0; r < b.length; r++) {
            for (int c = 0; c < b[0].length; c++) {
                for (int[] d : dirs) {
                    if (run(b, r, c, d[0], d[1], p) >= WIN_LENGTH) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    // True if the board is full and nobody has won. (Written by Mongkul)
    public static boolean isDraw(char[][] b) {
        if (checkWin(b, 'X') || checkWin(b, 'O')) {
            return false;
        }

        for (int r = 0; r < b.length; r++) {
            for (int c = 0; c < b[0].length; c++) {
                if (b[r][c] == '.') {
                    return false;
                }
            }
        }
        return true;
    }

    // TEST: run this file alone with  java Board
    // to prove a disc lands. (Written by Virakboth)
    public static void main(String[] args) {
        // TODO (Virakboth): createBoard(), printBoard, dropDisc, printBoard again.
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
