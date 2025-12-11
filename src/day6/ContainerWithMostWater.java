package day6;

//Container With Most Water || Two Pointers ||

public class ContainerWithMostWater {

        public static void main(String[] args) {
            int[] height = {1, 8, 6, 2, 5, 4, 8, 3, 7};
            System.out.println("Maximum water that can be stored: " + maxArea(height));
        }

        /**
         * Finds the maximum area of water that can be contained
         * between two lines using the two-pointer technique.
         *
         * Time Complexity: O(n)
         * Space Complexity: O(1)
         */
        public static int maxArea(int[] height) {
            int left = 0;                      // left pointer
            int right = height.length - 1;     // right pointer
            int maxArea = 0;                   // stores the maximum area found so far

            // Move pointers towards each other
            while (left < right) {
                // Step 1️⃣: Calculate the current width between lines
                int width = right - left;

                // Step 2️⃣: Determine the height of the water (limited by the shorter line)
                int minHeight = Math.min(height[left], height[right]);

                // Step 3️⃣: Calculate the current area
                int currentArea = width * minHeight;

                // Step 4️⃣: Update the maximum area if we found a bigger one
                if (currentArea > maxArea) {
                    maxArea = currentArea;
                }

                // Step 5️⃣: Move the pointer with the smaller height inward
                // → Because moving the taller line won’t increase the height
                if (height[left] < height[right]) {
                    left++;    // move left pointer forward to try a taller line
                } else {
                    right--;   // move right pointer backward
                }
            }

            return maxArea;
        }
    }


