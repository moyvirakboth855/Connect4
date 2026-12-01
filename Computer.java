// Computer.java — computer opponent. Written by Phat.
// Order: findWinningColumn → randomLegalColumn → computerMove.

public class Computer {

    // Returns a column where p wins immediately, or -1. (Written by Phat)
    public static int findWinningColumn(char[][] b, char p) {
        for (int col = 0; col < Board.COLS; col++) {
            int row = Board.ROWS - 1;
            while (row >= 0 && b[row][col] != Board.EMPTY) {
                row--;
            }

            if (row >= 0) {
                b[row][col] = p;                    // drop a test disc
                boolean wins = Board.checkWin(b, p);
                b[row][col] = Board.EMPTY;          // undo it

                if (wins) {
                    return col;
                }
            }
        }
        return -1;

    }

    // Returns a random non-full column, or -1 when the board is full. (Written by Phat)
    public static int randomLegalColumn(char[][] b) {
        // Guard: if no column is free, return -1 instead of looping forever.
        int emptyColumns = 0;
        for (int c = 0; c < Board.COLS; c++) {
            if (b[0][c] == Board.EMPTY) {
                emptyColumns++;
            }
        }
        if (emptyColumns == 0) {
            return -1;
        }

        int col;
        do {
            col = (int) (Math.random() * Board.COLS);
        } while (b[0][col] != Board.EMPTY);
        return col;
    }

    // Computer move: win, else block, else random. (Written by Phat)
    public static int computerMove(char[][] b, char me, char human) {
        int col = findWinningColumn(b, me);
        if (col == -1) {
            col = findWinningColumn(b, human);
        }
        if (col == -1) {
            col = randomLegalColumn(b);
        }
        return col;
    }
}
