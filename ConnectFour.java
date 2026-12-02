// ConnectFour.java — menu, input, game loop. Written by Pitou. RUN THIS FILE.
// Pitou writes: readMode, readColumn, chooseColumn, playGame, main.
// BONUS (Pitou): playMatch, printScore, isUndoCommand, undo hook in playGame.
import java.util.Scanner;

public class ConnectFour {

    // Signal value returned by readColumn when the player asks to undo.
    public static final int UNDO = -2;

    // Asks for game mode (1 = two players, 2 = vs computer), rejects bad input. (Written by Pitou)
    public static int readMode(Scanner sc) {
        while (true) {
            System.out.println("Select game mode:");
            System.out.println("  1 - Two players");
            System.out.println("  2 - Play vs Computer");
            System.out.print("Enter 1 or 2: ");

            String line = sc.nextLine().trim();
            if (line.equals("1")) {
                return 1;
            }
            if (line.equals("2")) {
                return 2;
            }
            System.out.println("Invalid input. Please enter 1 or 2.\n");
        }
    }

    // Asks a y/n question, rejects anything else. (Written by Pitou)
    static boolean readYesNo(Scanner sc, String question) {
        while (true) {
            System.out.print(question + " (y/n): ");
            String line = sc.nextLine().trim();
            if (line.equalsIgnoreCase("y")) {
                return true;
            }
            if (line.equalsIgnoreCase("n")) {
                return false;
            }
            System.out.println("Invalid input. Please enter y or n.");
        }
    }

    // Asks player p for a column 1..COLS (or undo), rejects bad input and full columns. (Written by Pitou)
    public static int readColumn(Scanner sc, char[][] b, char p) {
        while (true) {
            System.out.print("Player " + p + ", choose column (1-" + Board.COLS + ", 0/u = undo): ");
            String line = sc.nextLine().trim();

            if (isUndoCommand(line)) {
                return UNDO;
            }

            boolean allDigits = line.length() > 0 && line.length() <= 3;
            int typed = 0;
            for (int k = 0; k < line.length() && allDigits; k++) {
                char ch = line.charAt(k);
                if (ch < '0' || ch > '9') {
                    allDigits = false;
                } else {
                    typed = typed * 10 + (ch - '0');
                }
            }

            int col = typed - 1;
            if (!allDigits || col < 0 || col >= Board.COLS) {
                System.out.println("Invalid input. Enter a number from 1 to " + Board.COLS + ".");
            } else if (Board.isColumnFull(b, col)) {
                System.out.println("Column " + (col + 1) + " is full. Choose another.");
            } else {
                return col;
            }
        }
    }

    // Returns the computer's column on its turn (mode 2), else asks the human. (Written by Pitou)
    public static int chooseColumn(Scanner sc, char[][] b, char current, int mode) {
        if (mode == 2 && current == Board.P2) {
            int col = Computer.computerMove(b, Board.P2, Board.P1);
            System.out.println("Computer (" + Board.P2 + ") chooses column " + (col + 1) + ".");
            return col;
        }
        return readColumn(sc, b, current);
    }

    // Runs one full game. Returns 1 if X wins, 2 if O wins, 0 for a draw. (Written by Pitou)
    public static int playGame(Scanner sc, int mode) {
        char[][] b = Board.createBoard();
        char current = Board.P1;
        int moveCount = 0;
        int[] history = new int[Board.ROWS * Board.COLS];   // column of every move

        while (true) {
            System.out.println();
            System.out.println("========================================");
            System.out.println("Move #" + (moveCount + 1));
            Board.printBoard(b);

            int col = chooseColumn(sc, b, current, mode);

            if (col == UNDO) {
                int toUndo = (mode == 2) ? 2 : 1;   // vs computer: undo its move and yours
                if (moveCount < toUndo) {
                    System.out.println("Nothing to undo.");
                    continue;
                }
                for (int k = 0; k < toUndo; k++) {
                    moveCount--;
                    Board.undoLastMove(b, history[moveCount]);
                }
                if (mode == 1) {
                    current = (current == Board.P1) ? Board.P2 : Board.P1;
                }
                continue;
            }

            Board.dropDisc(b, col, current);
            history[moveCount] = col;
            moveCount++;

            if (Board.checkWin(b, current)) {
                System.out.println();
                System.out.println("========================================");
                Board.printBoard(b);
                if (mode == 2 && current == Board.P2) {
                    System.out.println("Computer (" + Board.P2 + ") wins in " + moveCount + " moves!");
                } else {
                    System.out.println("Player " + current + " wins in " + moveCount + " moves!");
                }
                return (current == Board.P1) ? 1 : 2;
            }

            if (Board.isDraw(b)) {
                System.out.println();
                System.out.println("========================================");
                Board.printBoard(b);
                System.out.println("Draw! The board is full after " + moveCount + " moves.");
                return 0;
            }

            current = (current == Board.P1) ? Board.P2 : Board.P1;
        }
    }

    // BONUS (Pitou): best of five with a score[2] array. score[0]=X, score[1]=O. (Written by Pitou)
    static void playMatch(Scanner sc, int mode) {
        int[] score = new int[2];
        int game = 1;
        while (score[0] < 3 && score[1] < 3) {
            System.out.println("\n##### GAME " + game + " #####");
            int result = playGame(sc, mode);
            if (result == 1) {
                score[0]++;
            } else if (result == 2) {
                score[1]++;
            } else {
                System.out.println("Draw: this game is replayed.");
                continue;
            }
            printScore(score);
            game++;
        }
        String winner = (score[0] == 3) ? "X" : "O";
        System.out.println("\n*** " + winner + " wins the match! ***");
    }

    // BONUS (Pitou): print the scoreboard, e.g. "X 2 - 1 O". (Written by Pitou)
    static void printScore(int[] score) {
        System.out.println("Score: " + Board.P1 + " " + score[0] + " - " + score[1] + " " + Board.P2);
    }

    // BONUS (Pitou): true if the typed text means undo ("0" or "u"). (Written by Pitou)
    static boolean isUndoCommand(String line) {
        String t = line.trim();
        return t.equals("0") || t.equalsIgnoreCase("u");
    }

    // Program entry point: welcome, pick mode, choose size, play. (Written by Pitou)
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== CONNECT FOUR ===");
        int mode = readMode(sc);

        if (readYesNo(sc, "Choose board size?")) {
            Board.chooseBoardSize(sc);       // must run BEFORE playGame
        }

        if (readYesNo(sc, "Play best of five?")) {
            playMatch(sc, mode);
        } else {
            playGame(sc, mode);
        }
        sc.close();
    }
}
