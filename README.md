# Connect Four — ITM 201 Group Project

Console-only Connect Four for two players, plus a computer opponent.
Built by a group of four over six weeks. **Chapters 1–8 only.**

Tiers: **CORE** (build all of it, or you cannot pass) → **GOOD** (a solid project) → **BONUS** (top marks, only after Core and Good work).

## Current status (checked 2026-12-01)

| Tier | Status | Evidence |
|------|--------|----------|
| **CORE** | ✅ Verified | `javac *.java` compiles; board prints 1–7; bad input (`abc`, blank, `0`, `8`) and full columns are rejected; discs land lowest-first; all four directions detected; full board → draw and stop. |
| **GOOD** | ✅ Verified | Mode 2 plays the computer; order is win → block → random; move counter and a separator line between turns. |
| **BONUS** | ⬜ Not started | Core and Good pass, so bonus work below is now open. |

> Remaining CORE rule to keep true for the demo: every method needs a `(Written by ...)` comment, and every member must explain their own lines. The per-file **START HERE** headers at the top of each `.java` show who writes what.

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

> **Team rule — don't edit another member's file.** `ConnectFour.java` is Pitou's: for everyone else it is **suggestion-only** — leave a `// SUGGESTION (Pitou)` comment in the code and let Pitou apply it (changing his code directly confuses him). Virakboth and Mongkul each stay inside their labelled section of `Board.java`; Phat owns `Computer.java`.

## Member Tasks

| Member | File | Methods to write |
|--------|------|------------------|
| Virakboth | `Board.java` | `createBoard`, `printBoard`, `dropDisc`, `isColumnFull`, `isBoardFull` |
| Mongkul | `Board.java` | `run`, `checkWin`, `isDraw` |
| Phat | `Computer.java` | `findWinningColumn`, `randomLegalColumn`, `computerMove` |
| Pitou | `ConnectFour.java` | `readMode`, `readColumn`, `chooseColumn`, `playGame`, `main` |

Fill in each stub body and keep the signature as written. Rename a method or change its parameters only after telling the whole group.

> **Where to start in the code:** every `.java` file now opens with a `// ===== START HERE -- who edits what =====` header. That block names the methods each person owns and the section marker to write under, so each member adds code only in their own place. Every method also carries a `(Written by ...)` comment (required by CORE rule 6).

> Comments in the `.java` files were simplified to one line each — same meaning, just shorter, so don't be surprised by the trimmed comments.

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

- [x] 6 × 7 `char[][]` board, printed with column numbers **1–7** on top.
- [x] Ask the current player for a column; reject anything that is not **1–7**, and reject a column that is already full.
- [x] Drop a disc to the **lowest empty row** of that column.
- [x] Detect four in a row in **all four directions**: across, down, both diagonals.
- [x] Detect a full board with no winner → **draw**. Announce the result and stop.

**Done when:** two people can play a full game on one keyboard, and every line is explainable.

## GOOD — a solid project has these

- [x] Computer opponent you can play against alone.
- [x] Computer priority: **1)** take its own winning move, **2)** block the human's winning move, **3)** pick a random legal column.
- [x] Move counter and a clear gap between turns so the screen stays readable.

## BONUS — only after Core and Good work

Core and Good are verified (see status above). Start these in this order — **best of five → undo → board size** — because each one builds on the last. Keep every method `static`, Chapters 1–8 only (arrays, loops, `Scanner`, `Math`).

Every bonus already has an **empty stub method waiting in the code**, so each member can start immediately.

| # | Feature | Owner | Function to fill in | File |
|---|---------|-------|---------------------|------|
| 1 | Best of five + scoreboard array | Pitou | `playMatch(Scanner sc, int mode)` and `printScore(int[] score)` | `ConnectFour.java` |
| 2 | Undo the last move | Virakboth | `undoLastMove(char[][] b, int col)` | `Board.java` |
| 2 | Undo — caller side | Pitou | `isUndoCommand(String line)` + call it in `playGame` | `ConnectFour.java` |
| 3 | Choose board size and win length | Mongkul | `chooseBoardSize(Scanner sc)` + the `WIN_LENGTH` field | `Board.java` |

Find them fast: read the short header at the top of each file, then look for the `// BONUS (Name):` lines.

> Best-of-five is Pitou's work: `ConnectFour.java` is his file, so Phat may advise but **Pitou commits the scoreboard code**.

### Bonus 1 — Best of five + scoreboard array (Pitou, `ConnectFour.java`)

- Add a `static int[] score = new int[2];` (`score[0]` = X, `score[1]` = O). That is the required array.
- Wrap the single game in a loop of **up to 5 games**: reset the board each round, play, then add 1 to the winner's slot.
- Stop early when one side reaches 3 wins ("best of five").
- After every game print the scoreboard, e.g. `X 2 - 1 O`, and announce the match winner.
- Keep the move counter working per game, and total moves if you like.
- **Your stub (already in `ConnectFour.java`):**
  ```java
  static void playMatch(Scanner sc, int mode) { }   // TODO (Pitou)
  static void printScore(int[] score) { }           // TODO (Pitou)
  ```
- **Done when:** after a match you can see the running score and the match result, and nothing crashes between games.

### Bonus 2 — Undo the last move (Virakboth + Pitou)

- **Virakboth** fills the stub in `Board.java` (right after `isBoardFull`):
  ```java
  static int undoLastMove(char[][] b, int col) { return -1; }   // TODO (Virakboth)
  ```
  Set the top filled cell back to `EMPTY` and return its 1-based row, or `-1` if empty.
- **Pitou** fills the stub in `ConnectFour.java`:
  ```java
  static boolean isUndoCommand(String line) { return false; }   // TODO (Pitou)
  ```
  Then in `playGame`: record `int lastCol`, and if `isUndoCommand(line)` is true call `Board.undoLastMove(b, lastCol)` and do **not** switch players.
- Undo should also lower `moveCount` by one so the counter stays honest.
- **Done when:** after a move you can undo it and the board, move counter and turn all roll back correctly.

### Bonus 3 — Choose board size and win length (Mongkul, `Board.java`)

- Board widths **8–9** work immediately; **10+** needs Pitou's suggestion.
- `WIN_LENGTH = 4` and `chooseBoardSize(Scanner sc)` stubs are already in the MONGKUL section of `Board.java`.
- `checkWin` **already uses** `>= WIN_LENGTH`, and `printBoard` **already loops to `COLS`** — so Mongkul only has to fill `chooseBoardSize` (read ROWS 2–12, COLS 2–20, WIN_LENGTH 2..max with a `while (true)` digit loop).
- **Pitou's part (suggestion only):** `readColumn` in `ConnectFour.java` still accepts only columns 1–7. A commented `// SUGGESTION (Pitou)` block is inside that file; Pitou must apply it (use `Board.COLS` + 2-digit input) before a board wider than 9 works. Nobody else edits his file.
- **Done when:** 8×8 with win length 5 plays correctly and 2-digit columns work (after Pitou applies the suggestion).

### Bonus 4 — Polish + demo script (Pitou, `ConnectFour.java`)

Optional, last. Tidy the menu text, make the turn gap consistent, and write the 5-minute demo script that says which member explains which method. No new stub needed.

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
