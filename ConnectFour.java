// ConnectFour.java
// Menu, input and game loop. Written by Pitou. RUN THIS FILE.
import java.util.Scanner;

public class ConnectFour {
    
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
    
    public static int readColumn(Scanner sc, char[][] b, char p) {
        while (true) {
            System.out.print("Player " + p + ", choose column (1-7): ");
            String line = sc.nextLine().trim();

            if (line.length() == 1 && line.charAt(0) >= '1' && line.charAt(0) <= '7') {
                int col = line.charAt(0) - '1';
                if (Board.isColumnFull(b, col)) {
                    System.out.println("Column " + (col + 1) + " is full. Choose another.");
                } else {
                    return col;
                }
            } else {
                System.out.println("Invalid input. Enter a number from 1 to 7.");
            }
        }
    }

    public static int chooseColumn(Scanner sc, char[][] b, char current, int mode) {
        if (mode == 2 && current == Board.P2) {
            int col = Computer.computerMove(b, Board.P2, Board.P1);
            System.out.println("Computer (" + Board.P2 + ") chooses column " + (col + 1) + ".");
            return col;
        }
        return readColumn(sc, b, current);
    }

    public static void playGame(Scanner sc, int mode) {
        char[][] b = Board.createBoard();
        char current = Board.P1;
        int moveCount = 0;

        while (true) {
            System.out.println();
            System.out.println("========================================");
            System.out.println("Move #" + (moveCount + 1));
            Board.printBoard(b);

            int col = chooseColumn(sc, b, current, mode);
            Board.dropDisc(b, col, current);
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
                break;
            }

            if (Board.isDraw(b)) {
                System.out.println();
                System.out.println("========================================");
                Board.printBoard(b);
                System.out.println("Draw! The board is full after " + moveCount + " moves.");
                break;
            }

            current = (current == Board.P1) ? Board.P2 : Board.P1;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== CONNECT FOUR ===");
        int mode = readMode(sc);
        playGame(sc, mode);
        sc.close();
    }
}
