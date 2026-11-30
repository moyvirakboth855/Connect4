// Computer.java
// The computer opponent. Written by Phat.
// Uses only Math.random() and the Board methods. Chapters 1-8 only.

public class Computer {

    // Returns a column where p would win immediately, or -1.
    // Hint: drop a test disc, check Board.checkWin, then set the cell back
    // to Board.EMPTY. (Written by Phat)
    public static int findWinningColumn(char[][] b, char p) {
        throw new UnsupportedOperationException("TODO (Phat): findWinningColumn");
    }

    // Returns a random column that is not full.
    // Hint: Math.random() * Board.COLS, repeat while the column is full.
    // (Written by Phat)
    public static int randomLegalColumn(char[][] b) {
        throw new UnsupportedOperationException("TODO (Phat): randomLegalColumn");
    }

    // Chooses the computer move: win, else block the human, else random.
    // me = Board.P2, human = Board.P1. Returns a 0-based column. (Written by Phat)
    public static int computerMove(char[][] b, char me, char human) {
        throw new UnsupportedOperationException("TODO (Phat): computerMove");
    }
}
