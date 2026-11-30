# Connect Four (Java, Console)

A two-player Connect Four game that runs entirely in the console, with a computer opponent.
Built as our "Build Something Real" group project (25% of the final grade).

## Team and Files

The code is split into **3 files**. Each file only holds `static` methods, so there are no objects to create.

| File | Purpose | Who works on it |
|------|---------|-----------------|
| `Board.java` | The board, the display, and the rules (win/draw) | Virakboth (top half) and Mongkul (bottom half) |
| `Computer.java` | The computer opponent | Phat |
| `ConnectFour.java` | Menu, input, and the game loop (**run this file**) | Pitou |

| Member | File | Functions to write |
|--------|------|--------------------|
| Virakboth | `Board.java` | `createBoard`, `printBoard`, `dropDisc`, `isColumnFull`, `isBoardFull` |
| Pitou | `ConnectFour.java` | `readMode`, `readColumn`, `chooseColumn`, `playGame`, `main` |
| Mongkul | `Board.java` | `run`, `checkWin`, `isDraw` |
| Phat | `Computer.java` | `findWinningColumn`, `randomLegalColumn`, `computerMove` |

Virakboth and Mongkul share `Board.java`: each stays inside the section marked with their name so nobody edits the same lines.

## How to Run

Put all three files in the same folder, then:

```bash
javac *.java
java ConnectFour
```

Requires Java 8 or newer. Only `java.util.Scanner` and `Math` are used.

## How to Play

1. Choose a mode: two players, or play against the computer.
2. Players take turns typing a column number from **1 to 7**.
3. The disc falls to the lowest empty row of that column.
4. First to connect **four in a row** (across, down, or diagonal) wins.
5. If the board fills with no winner, it is a draw.

Invalid input (letters, empty line, numbers outside 1-7, a full column) is rejected and the player is asked again. The program never crashes on bad input.

## Project Rules We Follow

- Console only (`System.out` and `Scanner`).
- Chapters 1-8 only: no files, no libraries beyond `java.util.Scanner`, `java.util.Arrays` and `Math`.
- Methods, not one giant `main`: any method that does not fit on one screen is split in two (for example `chooseColumn` is split out of `playGame`).
- At least one 2D array used for something real: `char[][]` board (6 rows x 7 columns).
- Nothing the user types may crash the program.
- Every method has a comment saying what it does and **which member wrote it**.
- Every member must be able to explain any line of the program in the demo.

## Shared Agreements

Other files use these constants as `Board.ROWS`, `Board.COLS`, `Board.EMPTY`, `Board.P1`, `Board.P2` and call board methods as `Board.dropDisc(...)`, `Board.checkWin(...)`, and so on. The computer is called as `Computer.computerMove(...)`.

```java
    static final int ROWS = 6;
    static final int COLS = 7;
    static final char EMPTY = '.';
    static final char P1 = 'X';
    static final char P2 = 'O';   // Player 2 or the computer
    // (0,1) across, (1,0) down, (1,1) diagonal, (1,-1) other diagonal
    static final int[][] DIRS = {{0, 1}, {1, 0}, {1, 1}, {1, -1}};
```

- Empty cell is `'.'`, Player 1 is `'X'`, Player 2 / Computer is `'O'`.
- Columns shown to players are **1-7**, inside the code they are **0-6**.
- Change a method name or parameters only after telling the whole group.

---

## Virakboth: Board and Display

**File:** `Board.java` (top section, "VIRAKBOTH: board and display")

| Method | Purpose |
|--------|---------|
| `char[][] createBoard()` | Make a 6x7 board filled with empty cells |
| `void printBoard(char[][] b)` | Print the board with column numbers 1-7 on top |
| `int dropDisc(char[][] b, int col, char p)` | Drop a disc to the lowest empty row; return the row used |
| `boolean isColumnFull(char[][] b, int col)` | True if the top cell of the column is taken |
| `boolean isBoardFull(char[][] b)` | True if every column is full |

```java
    // Creates a 6x7 board filled with empty cells. (Written by Virakboth)
    public static char[][] createBoard() {
        char[][] b = new char[ROWS][COLS];
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                b[r][c] = EMPTY;
            }
        }
        return b;
    }

    // Prints the board with column numbers 1-7 on top. (Written by Virakboth)
    public static void printBoard(char[][] b) {
        System.out.println();
        System.out.println(" 1 2 3 4 5 6 7");
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                System.out.print(" " + b[r][c]);
            }
            System.out.println();
        }
        System.out.println();
    }

    // Drops a disc to the lowest empty row of the column and returns that row.
    // Returns -1 if the column is full. (Written by Virakboth)
    public static int dropDisc(char[][] b, int col, char p) {
        for (int r = ROWS - 1; r >= 0; r--) {
            if (b[r][col] == EMPTY) {
                b[r][col] = p;
                return r;
            }
        }
        return -1;
    }

    // True if the top cell of the column is already taken. (Written by Virakboth)
    public static boolean isColumnFull(char[][] b, int col) {
        return b[0][col] != EMPTY;
    }

    // True if every column is full. (Written by Virakboth)
    public static boolean isBoardFull(char[][] b) {
        for (int c = 0; c < COLS; c++) {
            if (!isColumnFull(b, c)) {
                return false;
            }
        }
        return true;
    }
```

---

## Pitou: Input and Main Game Loop

**File:** `ConnectFour.java` (the whole file, add `import java.util.Scanner;` at the top)

| Method | Purpose |
|--------|---------|
| `int readMode(Scanner sc)` | Menu: 1 = two players, 2 = vs computer |
| `int readColumn(Scanner sc, char[][] b, char p)` | Ask for a column; reject empty lines, letters, values outside 1-7, and full columns; return a 0-based column |
| `int chooseColumn(Scanner sc, char[][] b, char current, int mode)` | Ask the human, or let the computer choose in mode 2 |
| `void playGame(Scanner sc, int mode)` | Turn loop, move counter, gap between turns, announce result |
| `void main(String[] args)` | Start the program |

```java
    // Asks which mode to play. Returns 1 (two players) or 2 (vs computer).
    // Only accepts exactly "1" or "2". (Written by Pitou)
    public static int readMode(Scanner sc) {
        while (true) {
            System.out.println("1) Two players");
            System.out.println("2) Play against the computer");
            System.out.print("Choose 1 or 2: ");
            String line = sc.nextLine().trim();
            if (line.equals("1")) {
                return 1;
            }
            if (line.equals("2")) {
                return 2;
            }
            System.out.println("Please type 1 or 2.");
        }
    }

    // Asks the player for a column. Rejects empty lines, letters, numbers
    // outside 1-7 and full columns. Returns a 0-based column. Uses String
    // checks instead of parsing, so it can never crash. (Written by Pitou)
    public static int readColumn(Scanner sc, char[][] b, char p) {
        while (true) {
            System.out.print("Player " + p + ", choose a column (1-7): ");
            String line = sc.nextLine().trim();
            if (line.length() != 1 || line.charAt(0) < '1' || line.charAt(0) > '7') {
                System.out.println("Invalid input. Type a single number from 1 to 7.");
                continue;
            }
            int col = line.charAt(0) - '1';
            if (Board.isColumnFull(b, col)) {
                System.out.println("That column is full. Pick another one.");
                continue;
            }
            return col;
        }
    }

    // Returns the column for the current turn: the computer decides in mode 2
    // when it is O's turn, otherwise the human is asked. (Written by Pitou)
    public static int chooseColumn(Scanner sc, char[][] b, char current, int mode) {
        if (mode == 2 && current == Board.P2) {
            int col = Computer.computerMove(b, Board.P2, Board.P1);
            System.out.println("Computer plays column " + (col + 1));
            return col;
        }
        return readColumn(sc, b, current);
    }

    // Runs one full game: turns, move counter, win/draw announcement.
    // mode 1 = two players, mode 2 = player X vs computer O. (Written by Pitou)
    public static void playGame(Scanner sc, int mode) {
        char[][] board = Board.createBoard();
        char current = Board.P1;
        int moves = 0;

        while (true) {
            Board.printBoard(board);
            System.out.println("Move " + (moves + 1));

            int col = chooseColumn(sc, board, current, mode);
            Board.dropDisc(board, col, current);
            moves++;

            if (Board.checkWin(board, current)) {
                Board.printBoard(board);
                System.out.println("Player " + current + " wins in " + moves + " moves!");
                return;
            }
            if (Board.isDraw(board)) {
                Board.printBoard(board);
                System.out.println("It's a draw!");
                return;
            }

            current = (current == Board.P1) ? Board.P2 : Board.P1;
            System.out.println("\n------------------------------");
        }
    }

    // Starts the program. (Written by Pitou)
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== CONNECT FOUR ===");
        int mode = readMode(sc);
        playGame(sc, mode);
        sc.close();
    }
```

---

## Mongkul: Win and Draw Detection

**File:** `Board.java` (bottom section, "MONGKUL: win and draw detection")

| Method | Purpose |
|--------|---------|
| `int run(char[][] b, int r, int c, int dr, int dc, char p)` | Count consecutive discs of player `p` from a cell in one direction |
| `boolean checkWin(char[][] b, char p)` | Scan every cell in all four directions; true if any run is 4 or more |
| `boolean isDraw(char[][] b)` | Board full and no winner |

One `run` method called with the four direction pairs in `DIRS`, not four copied blocks.

```java
    // Counts consecutive discs of player p starting at (r,c) going in
    // direction (dr,dc). (Written by Mongkul)
    public static int run(char[][] b, int r, int c, int dr, int dc, char p) {
        int n = 0;
        while (r >= 0 && r < b.length
                && c >= 0 && c < b[r].length
                && b[r][c] == p) {
            n++;
            r += dr;
            c += dc;
        }
        return n;
    }

    // True if player p has four in a row anywhere on the board.
    // Tries every cell in all four directions. (Written by Mongkul)
    public static boolean checkWin(char[][] b, char p) {
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                for (int[] d : DIRS) {
                    if (run(b, r, c, d[0], d[1], p) >= 4) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    // True if the board is full and nobody has won. (Written by Mongkul)
    public static boolean isDraw(char[][] b) {
        return isBoardFull(b) && !checkWin(b, P1) && !checkWin(b, P2);
    }
```

---

## Phat: Computer Opponent

**File:** `Computer.java` (the whole file)

| Method | Purpose |
|--------|---------|
| `int findWinningColumn(char[][] b, char p)` | Return the column where `p` would win, or -1 |
| `int randomLegalColumn(char[][] b)` | Pick a random column that is not full |
| `int computerMove(char[][] b, char me, char human)` | Choose a column using the priority rules below |

Computer priority: **1)** take a winning move, **2)** block the human's winning move, **3)** pick a random legal column.

```java
    // Returns a column where player p would win by dropping a disc, or -1.
    // Drops a test disc, checks for a win, then removes it again. (Written by Phat)
    public static int findWinningColumn(char[][] b, char p) {
        for (int c = 0; c < Board.COLS; c++) {
            if (!Board.isColumnFull(b, c)) {
                int row = Board.dropDisc(b, c, p);
                boolean wins = Board.checkWin(b, p);
                b[row][c] = Board.EMPTY; // undo the test disc
                if (wins) {
                    return c;
                }
            }
        }
        return -1;
    }

    // Returns a random column that is not full. Only call if the board
    // is not full. (Written by Phat)
    public static int randomLegalColumn(char[][] b) {
        int c;
        do {
            c = (int) (Math.random() * Board.COLS);
        } while (Board.isColumnFull(b, c));
        return c;
    }

    // Chooses the computer's column: win if possible, else block the human,
    // else random. Returns a 0-based column. (Written by Phat)
    public static int computerMove(char[][] b, char me, char human) {
        int c = findWinningColumn(b, me);
        if (c != -1) {
            return c;
        }
        c = findWinningColumn(b, human);
        if (c != -1) {
            return c;
        }
        return randomLegalColumn(b);
    }
```

---

## Bonus Features (only after Core and Good work)

| Feature | Owner | File |
|---------|-------|------|
| Undo the last move | Virakboth | `Board.java` and `ConnectFour.java` |
| Best of five with scoreboard array | Phat | `ConnectFour.java` |
| Custom board size and win length | Mongkul | `Board.java` |
| Polish and demo script | Pitou | `ConnectFour.java` |
