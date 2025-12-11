package day8;

/*
 * GameOfLife.java
 * Implementation of Conway's Game of Life (in-place) with detailed comments.
 *
 * Approach: We perform the update in-place using a 2-bit encoding for each cell:
 *  - bit 0 (LSB): current state (0 = dead, 1 = live)
 *  - bit 1: next state (0 = dead, 1 = live)
 *
 * During neighbor counting we only look at the LSB of neighbors (their current state).
 * After we compute the next state for every cell we shift each cell right by 1 to set
 * the next state as the current state.
 *
 * This avoids allocating an extra matrix and keeps O(1) extra space (ignoring input).
 *
 * Rules (Conway):
 *  1. Any live cell with fewer than two live neighbors dies (under-population).
 *  2. Any live cell with two or three live neighbors lives on.
 *  3. Any live cell with more than three live neighbors dies (over-population).
 *  4. Any dead cell with exactly three live neighbors becomes a live cell (reproduction).
 *
 * Time complexity: O(m * n) where m,n are board dimensions (we visit each cell and count up to 8 neighbors).
 * Space complexity: O(1) extra space (in-place).
 */

public class GameOfLife {

    // Directions for the 8 neighbors (row, col)
    private static final int[][] NEIGHBORS = {
            {-1, -1}, {-1, 0}, {-1, 1},
            {0, -1},           {0, 1},
            {1, -1},  {1, 0},  {1, 1}
    };

    /**
     * Updates the input board to the next state according to Conway's Game of Life rules.
     * The update is done in-place using bit-encoding: LSB = current state, 2nd bit = next state.
     *
     * @param board 2D int matrix where 0 = dead, 1 = live
     */
    public static void gameOfLife(int[][] board) {
        if (board == null || board.length == 0) return;
        int rows = board.length;
        int cols = board[0].length;

        // First pass: compute next state and store it in 2nd bit of each cell
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                int liveNeighbors = countLiveNeighbors(board, r, c, rows, cols);
                int currentState = board[r][c] & 1; // LSB

                // Apply Conway's rules and set bit 1 to 1 if next state is live
                if (currentState == 1) {
                    // Live cell stays live only if it has 2 or 3 live neighbors
                    if (liveNeighbors == 2 || liveNeighbors == 3) {
                        board[r][c] |= 2; // set 2nd bit -> next state = live
                    }
                    // else next state bit stays 0 (dies)
                } else {
                    // Dead cell becomes live only if it has exactly 3 live neighbors
                    if (liveNeighbors == 3) {
                        board[r][c] |= 2; // set 2nd bit -> next state = live
                    }
                }
            }
        }

        // Second pass: shift every cell right by 1 to make the next state the current state
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                board[r][c] >>= 1; // next state becomes current state (0 or 1)
            }
        }
    }

    // Count live neighbors using only the LSB of each neighbor (their original/current state)
    private static int countLiveNeighbors(int[][] board, int r, int c, int rows, int cols) {
        int count = 0;
        for (int[] d : NEIGHBORS) {
            int nr = r + d[0];
            int nc = c + d[1];
            if (nr >= 0 && nr < rows && nc >= 0 && nc < cols) {
                count += (board[nr][nc] & 1); // only the LSB is the current state
            }
        }
        return count;
    }

    // Helper to print the board to console for quick testing
    private static void printBoard(int[][] board) {
        for (int[] row : board) {
            for (int cell : row) {
                System.out.print((cell == 1 ? '■' : '·') + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    // Example usage and a few simple patterns
    public static void main(String[] args) {
        // Blinker (period 2 oscillator)
        int[][] blinker = {
                {0, 1, 0},
                {0, 1, 0},
                {0, 1, 0}
        };

        System.out.println("Blinker initial:");
        printBoard(blinker);
        gameOfLife(blinker);
        System.out.println("After 1 step:");
        printBoard(blinker);
        gameOfLife(blinker);
        System.out.println("After 2 steps (should match initial):");
        printBoard(blinker);

        // Glider (moves diagonally)
        int[][] glider = {
                {0, 1, 0, 0},
                {0, 0, 1, 0},
                {1, 1, 1, 0},
                {0, 0, 0, 0}
        };

        System.out.println("Glider initial:");
        printBoard(glider);
        for (int i = 1; i <= 4; i++) {
            gameOfLife(glider);
            System.out.println("After " + i + " step(s):");
            printBoard(glider);
        }
    }
}

