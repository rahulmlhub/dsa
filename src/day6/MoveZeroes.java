package day6;


import java.util.Arrays;

public class MoveZeroes {

    public static void main(String[] args) {
        int[] nums = {0, 1, 0, 3, 12};
        moveZeroes(nums);
        System.out.println("Array after moving zeroes: " + Arrays.toString(nums));
    }

    /**
     * Moves all zeros to the end of the array while maintaining the relative order of non-zero elements.
     *
     * Approach: Two Pointer Technique
     * --------------------------------
     * - Use one pointer (j) to keep track of the position to place the next non-zero element.
     * - Iterate through the array with another pointer (i).
     * - Whenever nums[i] != 0, swap nums[i] and nums[j], then increment j.
     * - By the end, all non-zero elements are shifted to the front, and zeros to the back.
     *
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public static void moveZeroes(int[] nums) {
        int j = 0; // Pointer for placing non-zero elements

        // Step 1️⃣: Traverse the array
        for (int i = 0; i < nums.length; i++) {

            // Step 2️⃣: If current element is non-zero
            if (nums[i] != 0) {
                // Swap current element with position j (only if i != j to avoid unnecessary swaps)
                if (i != j) {
                    int temp = nums[i];
                    nums[i] = nums[j];
                    nums[j] = temp;
                }
                // Move j to next position
                j++;
            }
        }
    }
}

