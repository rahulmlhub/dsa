package day4;

// Rotate Image || Rotate Matrix by 90 degree
public class RotateImage {
    public static void main(String[] args) {
        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        // Rotate clockwise
        rotate(matrix);
        System.out.println("Clockwise Rotation:");
        printMatrix(matrix);

        // Rotate anti-clockwise
        rotateAntiClockwise(matrix);
        System.out.println("Anti-Clockwise Rotation (Back to Original):");
        printMatrix(matrix);
    }

    /**
     * Rotates a square matrix 90° clockwise in place.
     * Steps:
     * 1. Transpose the matrix
     * 2. Reverse each row
     */
    static void rotate(int[][] matrix) {
        int n = matrix.length;

        // Step 1: Transpose matrix (swap across the diagonal)
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }

        // Step 2: Reverse each row to complete 90° rotation
        for (int i = 0; i < n; i++) {
            int low = 0;
            int high = n - 1;
            while (low < high) {
                int temp = matrix[i][low];
                matrix[i][low] = matrix[i][high];
                matrix[i][high] = temp;
                low++;
                high--;
            }
        }
    }

    /**
     * Rotates a square matrix 90° anti-clockwise in place.
     * Logic:
     * - Rotate layer by layer
     * - Perform a 4-way swap: top → left → bottom → right → top
     */
    static void rotateAntiClockwise(int[][] matrix) {
        int left = 0;
        int right = matrix.length - 1;

        // Process layers from outermost to innermost
        while (left < right) {
            for (int i = 0; i < right - left; i++) {
                int top = left;
                int bottom = right;

                // Save top-left
                int topLeft = matrix[top][left + i];

                // Move top-right → top-left
                matrix[top][left + i] = matrix[top + i][right];

                // Move bottom-right → top-right
                matrix[top + i][right] = matrix[bottom][right - i];

                // Move bottom-left → bottom-right
                matrix[bottom][right - i] = matrix[bottom - i][left];

                // Move saved top-left → bottom-left
                matrix[bottom - i][left] = topLeft;
            }
            left++;
            right--;
        }
    }

    /**
     * Utility function to print a 2D matrix
     */
    static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
        System.out.println();
    }
}
