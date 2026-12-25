//scanner kullandık kullanıcıdan girdileri almak için

import java.util.Scanner;

//burası global variableların olduğu yer
//veriyapıları olarak stack ve 2d array kullandık
//stack açık olarak görünmüyor.recoursive olarak bulunuyor
// 2d array matriksi kullanmaj için kullanıldı
public class GulsumTiling {
    static int[][] board;
    static int tileId;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println(" Gulsum Tiling Project <3  ");
        System.out.println("Enter -1 for 'n' to exit the program.\n");

        //try catch istenildiği gibi integer şeklinde value girildi mi kontrol etmek için

        while(true) {
            int n;
            while(true) {
                System.out.print("Enter value of n for grid size (2^n): ");

                try {
                    n = scanner.nextInt();
                    break;
                } catch (Exception var14) {
                    System.out.println("Error: Please enter a numberrrr!!!!");
                    scanner.nextLine();
                }
            }

            if (n == -1) {
                System.out.println("Exit (bb) ");
                scanner.close();
                return;
            }

            //

            if (n < 1) {
                System.out.println("n must be 1 or bigger!");
            } else {
                int size = (int)Math.pow((double)2.0F, (double)n);
                board = new int[size][size];
                tileId = 1;
                System.out.println("Grid Size: " + size + "x" + size);
                System.out.print("Enter row (x) and column (y) for the damage cell: ");

                int x;
                int y;
                try {
                    x = scanner.nextInt();
                    y = scanner.nextInt();
                } catch (Exception var15) {
                    System.out.println("Error: Coordinates must be integers!");
                    scanner.nextLine();
                    continue;
                }

                //TN=4T(N-1)+O(1)
                //ON^2

                if (x >= 0 && x < size && y >= 0 && y < size) {
                    System.out.println("\nWait..");
                    long startTime = System.nanoTime();
                    solve(size, 0, 0, x, y);
                    long endTime = System.nanoTime();
                    long duration = endTime - startTime;
                    double durationInMs = (double)duration / (double)1000000.0F;
                    printBoard(size);
                    System.out.println("\n--- Performance Report ---");
                    System.out.println("Input size (n): " + n + " (" + size + "x" + size + ")");
                    System.out.println("Time 1 (nanoseconds): " + duration);
                    System.out.println("Time 2 (milliseconds): " + durationInMs + " ms");
                    System.out.println("-.-.-.-.-.-.-.-.-.-.-.-.-.-\n");
                } else {
                    System.out.println("Error: Coordinates out of bounds! (Must be between 0 and " + (size - 1) + ")");
                }
            }
        }
    }

    public static void solve(int size, int tr, int tc, int dr, int dc) {
        if (size != 1) {
            int half = size / 2;
            int t = tileId++;
            if (dr < tr + half && dc < tc + half) {
                solve(half, tr, tc, dr, dc);
            } else {
                board[tr + half - 1][tc + half - 1] = t;
                solve(half, tr, tc, tr + half - 1, tc + half - 1);
            }

            if (dr < tr + half && dc >= tc + half) {
                solve(half, tr, tc + half, dr, dc);
            } else {
                board[tr + half - 1][tc + half] = t;
                solve(half, tr, tc + half, tr + half - 1, tc + half);
            }

            if (dr >= tr + half && dc < tc + half) {
                solve(half, tr + half, tc, dr, dc);
            } else {
                board[tr + half][tc + half - 1] = t;
                solve(half, tr + half, tc, tr + half, tc + half - 1);
            }

            if (dr >= tr + half && dc >= tc + half) {
                solve(half, tr + half, tc + half, dr, dc);
            } else {
                board[tr + half][tc + half] = t;
                solve(half, tr + half, tc + half, tr + half, tc + half);
            }

        }
    }

    public static void printBoard(int size) {
        System.out.println("Generated Tiling Matrix:");

        for(int i = 0; i < size; ++i) {
            for(int j = 0; j < size; ++j) {
                if (board[i][j] == 0) {
                    System.out.print("X\t");
                } else {
                    System.out.print(board[i][j] + "\t");
                }
            }

            System.out.println();
        }

    }
}