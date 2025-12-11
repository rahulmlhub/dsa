package day6;

//Approach Summary

//Use two pointers:
//start → beginning of the window
//end → end of the window
//Keep a running sum of the current window.
//Expand end to increase sum until it reaches/exceeds target.
//When sum >= target, update minLen and shrink the window from start
//to find a smaller valid subarray.
//Repeat until end reaches the end of the array.
public class MinimumSizeSubarraySum {

    public static void main(String[] args) {
        int target = 7;
        int[] nums = {2, 3, 1, 2, 4, 3};
        System.out.println("Minimum subarray length: " + minSubArrayLen(target, nums));
    }

    /**
     * Finds the minimum length of a contiguous subarray
     * such that the sum ≥ target using the Sliding Window technique.
     *
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public static int minSubArrayLen(int target, int[] nums) {
        int n = nums.length;
        int minLength = Integer.MAX_VALUE; // store minimum window length
        int sum = 0; // current window sum
        int start = 0; // left boundary of window

        // Step 1️⃣: Expand the window using the right pointer
        for (int end = 0; end < n; end++) {
            sum += nums[end]; // include current element in the sum

            // Step 2️⃣: Shrink window while sum >= target
            while (sum >= target) {
                // Update the minimum length
                minLength = Math.min(minLength, end - start + 1);

                // Remove the leftmost element and shrink window
                sum -= nums[start];
                start++;
            }
        }

        // Step 3️⃣: If no valid subarray found, return 0
        return (minLength == Integer.MAX_VALUE) ? 0 : minLength;
    }
}

