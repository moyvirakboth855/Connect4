// Computer.java
// The computer opponent. Written by Phat.
// Uses only Math.random() and the Board methods. Chapters 1-8 only.

public class Computer {

    // Returns a column where p would win immediately, or -1.
    // Hint: drop a test disc, check Board.checkWin, then set the cell back
    // to Board.EMPTY. (Written by Phat)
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

    // Returns a random column that is not full.
    // Hint: Math.random() * Board.COLS, repeat while the column is full.
    // (Written by Phat)

    public static int randomLegalColumn(char[][] b) {
        int col;
        do {
            col = (int) (Math.random() * Board.COLS);
        } while (b[0][col] != Board.EMPTY);
        return col;
    }

    // Chooses the computer move: win, else block the human, else random.
    // me = Board.P2, human = Board.P1. Returns a 0-based column. (Written by Phat)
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
