package day7;


import java.util.*;

public class SpiralMatrix {

    public static void main(String[] args) {
        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        System.out.println("Spiral Order: " + spiralOrder(matrix));
    }

    /**
     * Returns the elements of the matrix in spiral order.
     *
     * Approach:
     * ----------
     * 1️⃣ Define four boundaries: top, bottom, left, right.
     * 2️⃣ Traverse in the following order:
     *      - Left → Right  (top row)
     *      - Top → Bottom  (right column)
     *      - Right → Left  (bottom row)
     *      - Bottom → Top  (left column)
     * 3️⃣ After each traversal, move the corresponding boundary inward.
     * 4️⃣ Stop when all elements are visited (top > bottom or left > right).
     *
     * Time Complexity: O(m * n)
     * Space Complexity: O(1) (excluding output list)
     */
    public static List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> result = new ArrayList<>();

        if (matrix == null || matrix.length == 0) return result;

        int top = 0;
        int bottom = matrix.length - 1;
        int left = 0;
        int right = matrix[0].length - 1;

        // Continue until all elements are traversed
        while (top <= bottom && left <= right) {

            // Step 1️⃣: Traverse Left → Right along the top row
            for (int j = left; j <= right; j++) {
                result.add(matrix[top][j]);
            }
            top++; // Move top boundary down

            // Step 2️⃣: Traverse Top → Bottom along the right column
            for (int i = top; i <= bottom; i++) {
                result.add(matrix[i][right]);
            }
            right--; // Move right boundary left

            // Step 3️⃣: Traverse Right → Left along the bottom row (if still valid)
            if (top <= bottom) {
                for (int j = right; j >= left; j--) {
                    result.add(matrix[bottom][j]);
                }
                bottom--; // Move bottom boundary up
            }

            // Step 4️⃣: Traverse Bottom → Top along the left column (if still valid)
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    result.add(matrix[i][left]);
                }
                left++; // Move left boundary right
            }
        }

        return result;
    }
}

