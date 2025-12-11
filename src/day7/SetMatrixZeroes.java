package day7;

import java.util.Arrays;

public class SetMatrixZeroes {

    public static void main(String[] args) {
        int[][] matrix1 = {
                {1, 1, 1},
                {1, 0, 1},
                {1, 1, 1}
        };

        int[][] matrix2 = {
                {1, 1, 1},
                {1, 0, 1},
                {1, 1, 1}
        };

        int[][] matrix3 = {
                {1, 1, 1},
                {1, 0, 1},
                {1, 1, 1}
        };

        System.out.println("🔹 Original Matrix:");
        printMatrix(matrix1);

        System.out.println("\n1️⃣ Brute Force Approach:");
        setZeroesBruteForce(matrix1);
        printMatrix(matrix1);

        System.out.println("\n2️⃣ Better Approach (Extra Space):");
        setZeroesBetter(matrix2);
        printMatrix(matrix2);

        System.out.println("\n3️⃣ Optimal Approach (In-place using 1st Row & Col):");
        setZeroesOptimal(matrix3);
        printMatrix(matrix3);
    }

    // 🧾 Utility to print the matrix
    static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            System.out.println(Arrays.toString(row));
        }
    }

    // ---------------------------------------------------------------
    // 1️⃣ BRUTE FORCE APPROACH — O(m×n×(m+n)) | O(1)
    // ---------------------------------------------------------------
    /**
     * Logic:
     * ------
     * - Traverse matrix, whenever you find 0, mark its row and column as -1 (temporary marker)
     * - After first pass, convert all -1 → 0
     * ⚠️ Use -1 marker because 0 already means "to zero out"
     */
    static void setZeroesBruteForce(int[][] matrix) {
        int m = matrix.length, n = matrix[0].length;

        // Step 1️⃣: Mark rows & cols with -1 where element is 0
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] == 0) {
                    // Mark the entire row
                    for (int k = 0; k < n; k++) {
                        if (matrix[i][k] != 0) matrix[i][k] = -1;
                    }
                    // Mark the entire column
                    for (int k = 0; k < m; k++) {
                        if (matrix[k][j] != 0) matrix[k][j] = -1;
                    }
                }
            }
        }

        // Step 2️⃣: Convert all -1 to 0
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] == -1) matrix[i][j] = 0;
            }
        }
    }

    // ---------------------------------------------------------------
    // 2️⃣ BETTER APPROACH — O(m×n) | O(m+n)
    // ---------------------------------------------------------------
    /**
     * Logic:
     * ------
     * - Maintain two arrays:
     *      row[i] = 1 → mark row i to be zeroed
     *      col[j] = 1 → mark col j to be zeroed
     * - Second pass: If row[i] or col[j] is 1 → set cell to 0
     */
    static void setZeroesBetter(int[][] matrix) {
        int m = matrix.length, n = matrix[0].length;
        int[] row = new int[m];
        int[] col = new int[n];

        // Step 1️⃣: Identify zero locations
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] == 0) {
                    row[i] = 1;
                    col[j] = 1;
                }
            }
        }

        // Step 2️⃣: Update cells based on row/col markers
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (row[i] == 1 || col[j] == 1) {
                    matrix[i][j] = 0;
                }
            }
        }
    }

    // ---------------------------------------------------------------
    // 3️⃣ OPTIMAL APPROACH — O(m×n) | O(1)
    // ---------------------------------------------------------------
    /**
     * Logic:
     * ------
     * - Use 1st row & 1st col as marker arrays (instead of extra arrays)
     * - matrix[i][0] = 0 → means row i should be zeroed
     * - matrix[0][j] = 0 → means col j should be zeroed
     * Steps:
     * ------
     * 1. Check if first row or first col has any zeros (keep flags)
     * 2. Mark 0s in first row/col for others
     * 3. Use markers to set rest of matrix to 0
     * 4. Finally, handle first row & first col based on saved flags
     */
    static void setZeroesOptimal(int[][] matrix) {
        int m = matrix.length, n = matrix[0].length;

        boolean firstRowZero = false;
        boolean firstColZero = false;

        // Step 1️⃣: Check first row and col for zeros
        for (int j = 0; j < n; j++) {
            if (matrix[0][j] == 0) firstRowZero = true;
        }
        for (int i = 0; i < m; i++) {
            if (matrix[i][0] == 0) firstColZero = true;
        }

        // Step 2️⃣: Use 1st row & col as markers
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (matrix[i][j] == 0) {
                    matrix[i][0] = 0;
                    matrix[0][j] = 0;
                }
            }
        }

        // Step 3️⃣: Set zeroes based on markers
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (matrix[i][0] == 0 || matrix[0][j] == 0) {
                    matrix[i][j] = 0;
                }
            }
        }

        // Step 4️⃣: Handle first row & col
        if (firstRowZero) {
            for (int j = 0; j < n; j++) matrix[0][j] = 0;
        }
        if (firstColZero) {
            for (int i = 0; i < m; i++) matrix[i][0] = 0;
        }
    }
}

