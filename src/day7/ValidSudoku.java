package day7;


import java.util.HashSet;

public class ValidSudoku {

    public static void main(String[] args) {
        char[][] board = {
                {'5', '3', '.', '.', '7', '.', '.', '.', '.'},
                {'6', '.', '.', '1', '9', '5', '.', '.', '.'},
                {'.', '9', '8', '.', '.', '.', '.', '6', '.'},
                {'8', '.', '.', '.', '6', '.', '.', '.', '3'},
                {'4', '.', '.', '8', '.', '3', '.', '.', '1'},
                {'7', '.', '.', '.', '2', '.', '.', '.', '6'},
                {'.', '6', '.', '.', '.', '.', '2', '8', '.'},
                {'.', '.', '.', '4', '1', '9', '.', '.', '5'},
                {'.', '.', '.', '.', '8', '.', '.', '7', '9'}
        };

        System.out.println("Is Sudoku valid? " + isValidSudoku(board));
    }

    /**
     * Checks if a given 9x9 Sudoku board is valid.
     *
     * Approach:
     * ----------
     * 1️⃣ Use three arrays of HashSets to track seen numbers:
     *    - rows[i] → digits seen in row i
     *    - cols[j] → digits seen in column j
     *    - boxes[k] → digits seen in 3x3 sub-box k
     * 2️⃣ Iterate through each cell:
     *    - Skip '.' (empty cells)
     *    - Check for duplicates in corresponding row, column, and box
     *    - If found, return false
     * 3️⃣ If no duplicates found → valid Sudoku
     *
     * Time Complexity: O(81) → constant (9x9)
     * Space Complexity: O(81) → constant
     */
    public static boolean isValidSudoku(char[][] board) {
        HashSet<Character>[] rows = new HashSet[9];
        HashSet<Character>[] cols = new HashSet[9];
        HashSet<Character>[] boxes = new HashSet[9];

        // Initialize HashSets for all 9 rows, columns, and boxes
        for (int i = 0; i < 9; i++) {
            rows[i] = new HashSet<>();
            cols[i] = new HashSet<>();
            boxes[i] = new HashSet<>();
        }

        // Traverse each cell of the board
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                char c = board[i][j];

                // Step 1️⃣: Skip empty cells
                if (c == '.') continue;

                // Step 2️⃣: Calculate box index (0–8)
                int boxIndex = (i / 3) * 3 + (j / 3);

                // Step 3️⃣: Check for duplicates
                if (rows[i].contains(c) || cols[j].contains(c) || boxes[boxIndex].contains(c)) {
                    return false;
                }

                // Step 4️⃣: Mark character as seen
                rows[i].add(c);
                cols[j].add(c);
                boxes[boxIndex].add(c);
            }
        }

        // Step 5️⃣: No rule violations found
        return true;
    }
}
