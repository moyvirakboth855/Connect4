# Connect Four — ITM 201 Group Project

Console-only Connect Four for two players, plus a computer opponent.
Built by a group of four over six weeks. **Chapters 1–8 only.**

Tiers: **CORE** (build all of it, or you cannot pass) → **GOOD** (a solid project) → **BONUS** (top marks, only after Core and Good work).

This README is the plan. Each member writes their own methods; the starting files already contain every method as a `// TODO` stub with the right name, parameters and owner comment.

## The Rules — apply to the whole project

1. **Console only** — everything through `System.out` and `Scanner`. No windows, buttons or graphics.
2. **Chapters 1–8 only** — no objects, no files, no libraries beyond `java.util.Scanner`, `java.util.Arrays` and `Math`.
3. **Methods, not one giant `main`.** If a method does not fit on one screen, split it in two.
4. **At least one 2D array, used for something real** — the `char[][]` board (6 rows × 7 columns).
5. **Nothing the user types may crash the program** — not letters, not `99`, not an empty line.
6. **Every method has a comment** saying what it does **and which member wrote it**.
7. In the demo, **every member must be able to explain any line** of the program. Code you cannot explain scores nothing.

## Team and Files

Three files. Each holds only `static` methods, so no objects are created anywhere.

| File | What it holds | Owner |
|------|---------------|-------|
| `Board.java` | Board, display, and win/draw rules | Virakboth (top) + Mongkul (bottom) |
| `Computer.java` | Computer opponent | Phat |
| `ConnectFour.java` | Menu, input, game loop — **run this file** | Pitou |

Virakboth and Mongkul share `Board.java`. Each stays inside the section marked with their name, so nobody edits the same lines.

## Member Tasks

| Member | File | Methods to write |
|--------|------|------------------|
| Virakboth | `Board.java` | `createBoard`, `printBoard`, `dropDisc`, `isColumnFull`, `isBoardFull` |
| Mongkul | `Board.java` | `run`, `checkWin`, `isDraw` |
| Phat | `Computer.java` | `findWinningColumn`, `randomLegalColumn`, `computerMove` |
| Pitou | `ConnectFour.java` | `readMode`, `readColumn`, `chooseColumn`, `playGame`, `main` |

Fill in each stub body and keep the signature as written. Rename a method or change its parameters only after telling the whole group.

## How to Run — and how the files connect

**All three `.java` files must stay in the same folder.** Same folder = the classes can see each other, so `ConnectFour.java` can call `Board.dropDisc(...)` and `Computer.computerMove(...)` with **no import**. Do not put them in subfolders.

Compile the whole folder at once, then run the file that has `main`:

```bash
cd Connect4          # go into the folder that holds the 3 files
javac *.java         # compiles all 3 files into .class files
java ConnectFour     # run the game (ConnectFour.java has main)
```

- `javac *.java` needs every file it depends on; compiling all of them together avoids "cannot find symbol" errors.
- `java ConnectFour` runs only the class named `ConnectFour` — it is the entry point.
- To test the board **alone** before the game is ready: `java Board` (Board.java has its own small `main`).
- Requires Java 8+. Only `Scanner` and `Math` are used.

## How to Play

1. Pick a mode: two players, or play against the computer.
2. Type a column number **1–7**.
3. The disc falls to the lowest empty row of that column.
4. First to connect **four in a row** — across, down or diagonal — wins.
5. If the board fills with no winner, it is a draw.

Bad input (letters, blank line, `0`, `8`, a full column) is rejected and the player is asked again.

## Shared Agreements

Other files call the board through these names. Agree with the whole group before changing any of them.

```java
static int ROWS = 6;
static int COLS = 7;
static char EMPTY = '.';
static char P1 = 'X';
static char P2 = 'O';   // player 2 or the computer
```

Plain `static` variables (no `final`) — that is all Chapters 1–8 need. `DIRS` lives inside `checkWin` as a local `int[][]`, exactly like the booklet example.

- Columns shown to the player are **1–7**; inside the code they are **0–6** (`col = typed - 1`).
- Methods are called as `Board.dropDisc(...)`, `Board.checkWin(...)`, `Computer.computerMove(...)`.
- Empty cell `'.'`, Player 1 `'X'`, Player 2 / Computer `'O'`.

## CORE — must build all of this

- [ ] 6 × 7 `char[][]` board, printed with column numbers **1–7** on top.
- [ ] Ask the current player for a column; reject anything that is not **1–7**, and reject a column that is already full.
- [ ] Drop a disc to the **lowest empty row** of that column.
- [ ] Detect four in a row in **all four directions**: across, down, both diagonals.
- [ ] Detect a full board with no winner → **draw**. Announce the result and stop.

**Done when:** two people can play a full game on one keyboard, and every line is explainable.

## GOOD — a solid project has these

- [ ] Computer opponent you can play against alone.
- [ ] Computer priority: **1)** take its own winning move, **2)** block the human's winning move, **3)** pick a random legal column.
- [ ] Move counter and a clear gap between turns so the screen stays readable.

## BONUS — only after Core and Good work

| Feature | Owner | File |
|---------|-------|------|
| Undo the last move | Virakboth | `Board.java` + `ConnectFour.java` |
| Best of five, scoreboard kept in an array | Phat | `ConnectFour.java` |
| Choose board size and win length | Mongkul | `Board.java` |
| Polish + demo script | Pitou | `ConnectFour.java` |

## Build Order — start here

Do not write the next step until the one before it works.

1. **Virakboth:** print an empty board, then drop one disc into column 4. Nothing else until the disc lands in the bottom row.
2. **Pitou:** read the mode and a column (reject bad input), then drop and print in a loop.
3. **Mongkul:** win check — **one** `run` method called with the four direction pairs.
4. **Phat:** computer move — win, block, random.

## Watch Out: four-in-a-row

Do not write four almost-identical blocks of code — one of them will be subtly wrong. Write ONE method that counts how far a line runs in a given direction, then call it with the four pairs:

```java
// (0,1) across        (1,0) down
// (1,1) diagonal      (1,-1) the other diagonal
int[][] dirs = {{0,1}, {1,0}, {1,1}, {1,-1}};

public static int run(char[][] b, int r, int c,
                      int dr, int dc, char p) {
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
```

`checkWin` is then just: try every cell, every direction, `run(...) >= 4`.

## Before the Demo

- [ ] `javac *.java` compiles with no errors.
- [ ] Every method has `(Written by ...)` in its comment.
- [ ] Typing letters, `0`, `8`, a full column, and pressing Enter alone never crash.
- [ ] Each member can explain the lines they wrote.
