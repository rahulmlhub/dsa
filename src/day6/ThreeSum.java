package day6;

//3 Sum || Two Pointers

import java.util.*;

public class ThreeSum {

    public static void main(String[] args) {
        int[] nums = {-1, 0, 1, 2, -1, -4};
        System.out.println("Triplets with sum = 0: " + threeSum(nums));
    }

    /**
     * Finds all unique triplets in the array which give the sum of zero.
     *
     * Approach:
     *  - Sort the array first (for two-pointer traversal)
     *  - Fix one element (nums[i])
     *  - Use two pointers (left, right) to find the other two elements
     *  - Avoid duplicates
     *
     * Time Complexity: O(n²)
     * Space Complexity: O(1) (excluding output list)
     */
    public static List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();

        // Step 1️⃣: Sort the array to make two-pointer technique possible
        Arrays.sort(nums);

        // Step 2️⃣: Traverse each element as a potential first element of the triplet
        for (int i = 0; i < nums.length - 2; i++) {

            // Skip duplicate values for the first element
            if (i > 0 && nums[i] == nums[i - 1]) continue;

            int left = i + 1;             // next element after i
            int right = nums.length - 1;  // last element

            // Step 3️⃣: Two-pointer search for remaining two numbers
            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];

                if (sum == 0) {
                    // Found a valid triplet
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));

                    // Move both pointers to find next possible combination
                    left++;
                    right--;

                    // Skip duplicate elements for left pointer
                    while (left < right && nums[left] == nums[left - 1]) left++;

                    // Skip duplicate elements for right pointer
                    while (left < right && nums[right] == nums[right + 1]) right--;

                } else if (sum < 0) {
                    // If sum is too small, move left pointer to increase the sum
                    left++;
                } else {
                    // If sum is too large, move right pointer to decrease the sum
                    right--;
                }
            }
        }

        return result;
    }
}

