# L-Tromino Tiling (Defective Chessboard) – Divide and Conquer in Java

A console application that tiles a **2ⁿ × 2ⁿ board with one damaged cell** using **L-shaped trominoes** (pieces made of 3 cells). It is a classic **divide-and-conquer** problem, implemented with recursion and a 2D array.

## How It Works

1. The board is split into **four quadrants**.
2. The damaged cell lies in exactly one of them.
3. One L-tromino is placed at the **center**, covering one cell in each of the other three quadrants.
4. Now every quadrant has exactly one "damaged" cell, so the same method is applied **recursively** until the size is 1.

Each tromino gets a unique number, so the cells with the same number form one L-shaped piece.

## Features

- Board size chosen by the user (2ⁿ × 2ⁿ) and any damaged cell position
- Input validation with `try-catch` (non-numeric input, out-of-range coordinates)
- Prints the tiled board as a numbered matrix (`X` = damaged cell)
- Performance report: run time in nanoseconds and milliseconds

## Complexity

- Recurrence: **T(N) = 4·T(N/2) + O(1)**
- Time complexity: **O(N²)** for an N × N board, i.e. proportional to the number of cells
- Data structures: **2D array** for the board, the **call stack** for recursion

## Example Output

n = 3 (8 × 8 board), damaged cell at row 2, column 5:

```
Generated Tiling Matrix:
3   3   4   4   8   8   9   9
3   2   2   4   8   7   7   9
5   2   6   6   10  X   7   11
5   5   6   1   10  10  11  11
13  13  14  1   1   18  19  19
13  12  14  14  18  18  17  19
15  12  12  16  20  17  17  21
15  15  16  16  20  20  21  21

--- Performance Report ---
Input size (n): 3 (8x8)
Time 1 (nanoseconds): 8823
Time 2 (milliseconds): 0.008823 ms
```

## How to Run

**IntelliJ IDEA:** open the folder and run `src/GulsumTiling.java`.

**Terminal (Java 8+):**

```bash
javac -d out src/GulsumTiling.java
java -cp out GulsumTiling
```

Enter `-1` for `n` to exit the program.

## About

Data Structures and Algorithms assignment – Computer Engineering, Istanbul Topkapı University (January 2026).
