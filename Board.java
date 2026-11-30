// Board.java
// Board, display and rules. Shared by Virakboth (top) and Mongkul (bottom).
// Each member stays inside their own section. Chapters 1-8 only: no objects.

public class Board {

    // ---- Shared values: other files use these as Board.ROWS, Board.P1, ...
    // Plain static variables (no "final"), which is all Chapters 1-8 need.
    // Agree with the whole group before changing any value.
    static int ROWS = 6;
    static int COLS = 7;
    static char EMPTY = '.';
    static char P1 = 'X';
    static char P2 = 'O';   // player 2 or the computer

    // ===================================================================
    // VIRAKBOTH: board and display
    // ===================================================================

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

    // Prints the board with column numbers 1-7 on top. (Written by Virakboth)
    public static void printBoard(char[][] b) {
        for(int i = 1; i<=7; i++){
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

    // Drops disc p into column col at the lowest empty row and returns that
    // row, or -1 if the column is full. (Written by Virakboth)
    public static int dropDisc(char[][] b, int col, char p) {
        int j = col - 1;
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
        int j = col - 1;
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

    // ===================================================================
    // MONGKUL: win and draw detection
    // ===================================================================

    // Counts consecutive discs of p from (r,c) in direction (dr,dc).
    // One method for all four directions. See README "Watch Out". (Written by Mongkul)
    public static int run(char[][] b, int r, int c, int dr, int dc, char p) {
        throw new UnsupportedOperationException("TODO (Mongkul): run");
    }

    // True if p has four in a row anywhere: every cell, all four directions,
    // run(...) >= 4. Put this DIRS line inside checkWin (as in the booklet):
    // (0,1) across, (1,0) down, (1,1) diagonal, (1,-1) other diagonal
    // int[][] dirs = {{0, 1}, {1, 0}, {1, 1}, {1, -1}};  (Written by Mongkul)
    public static boolean checkWin(char[][] b, char p) {
        throw new UnsupportedOperationException("TODO (Mongkul): checkWin");
    }

    // True if the board is full and nobody has won. (Written by Mongkul)
    public static boolean isDraw(char[][] b) {
        throw new UnsupportedOperationException("TODO (Mongkul): isDraw");
    }

    // ===================================================================
    // TEST: run this file on its own to test the board
    // The booklet's "Start here": print an empty board, then drop one disc
    // into column 4. Run with:  java Board   (Written by Virakboth)
    // ===================================================================
    public static void main(String[] args) {

    }
}
