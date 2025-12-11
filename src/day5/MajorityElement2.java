package day5;

//Majority Element-2 (n/3) || Moore Voting Algorithm


import java.util.*;

public class MajorityElement2 {

    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 1, 2, 1, 1};
        System.out.println("Majority elements (> n/3): " + majorityElement(nums));
    }

    /**
     * Finds all elements appearing more than n/3 times in the array.
     * Uses the Extended Moore's Voting Algorithm (O(n) time, O(1) space).
     */
    public static List<Integer> majorityElement(int[] nums) {
        int n = nums.length;

        // Step 1️⃣: Initialize two candidates and their counts
        int count1 = 0, count2 = 0;
        Integer candidate1 = null, candidate2 = null;

        // Step 2️⃣: Find two potential majority candidates
        for (int num : nums) {
            if (candidate1 != null && num == candidate1) {
                // same as candidate1 → increase count1
                count1++;
            } else if (candidate2 != null && num == candidate2) {
                // same as candidate2 → increase count2
                count2++;
            } else if (count1 == 0) {
                // replace candidate1 if its count is zero
                candidate1 = num;
                count1 = 1;
            } else if (count2 == 0) {
                // replace candidate2 if its count is zero
                candidate2 = num;
                count2 = 1;
            } else {
                // reduce both counts if num matches neither candidate
                count1--;
                count2--;
            }
        }

        // Step 3️⃣: Verify actual counts (since candidates may not always be valid)
        count1 = 0;
        count2 = 0;
        for (int num : nums) {
            if (candidate1 != null && num == candidate1) count1++;
            else if (candidate2 != null && num == candidate2) count2++;
        }

        // Step 4️⃣: Add valid candidates to result
        List<Integer> result = new ArrayList<>();
        if (count1 > n / 3) result.add(candidate1);
        if (count2 > n / 3 && candidate1 != candidate2) result.add(candidate2);

        return result;
    }
}

