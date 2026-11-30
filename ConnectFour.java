// ConnectFour.java
// Menu, input and game loop. Written by Pitou. RUN THIS FILE.
import java.util.Scanner;

public class ConnectFour {

    // Menu: returns 1 (two players) or 2 (vs computer). Rejects anything
    // that is not exactly "1" or "2". (Written by Pitou)
    public static int readMode(Scanner sc) {
        throw new UnsupportedOperationException("TODO (Pitou): readMode");
    }

    // Asks the player for a column 1-7. Rejects blank lines, letters,
    // numbers outside 1-7 and full columns. Returns a 0-based column.
    // Hint: check the String with charAt, do not parse an int. (Written by Pitou)
    public static int readColumn(Scanner sc, char[][] b, char p) {
        throw new UnsupportedOperationException("TODO (Pitou): readColumn");
    }

    // Returns the column for this turn: the computer in mode 2 when it is
    // P2's turn, otherwise ask the human. (Written by Pitou)
    public static int chooseColumn(Scanner sc, char[][] b, char current, int mode) {
        throw new UnsupportedOperationException("TODO (Pitou): chooseColumn");
    }

    // One full game: create the board, turn loop, move counter, announce the
    // result. mode 1 = two players, mode 2 = player X vs computer O.
    // (Written by Pitou)
    public static void playGame(Scanner sc, int mode) {
        throw new UnsupportedOperationException("TODO (Pitou): playGame");
    }

    // Starts the program: Scanner, readMode, playGame, then close.
    // (Written by Pitou)
    public static void main(String[] args) {
        throw new UnsupportedOperationException("TODO (Pitou): main");
    }
}
