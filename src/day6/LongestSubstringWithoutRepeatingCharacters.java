package day6;

import java.util.HashMap;
import java.util.Map;

public class LongestSubstringWithoutRepeatingCharacters {

    public static void main(String[] args) {
        String s = "abcabcbb";
        System.out.println("Length of longest substring: " + lengthOfLongestSubstring(s));
    }

    /**
     * Optimized Sliding Window using HashMap
     * --------------------------------------
     * - HashMap stores the last seen index of each character.
     * - When a repeating character is found:
     *      Move the 'start' pointer to max(previous start, last index + 1).
     * - Update maxLength after each iteration.
     *
     * Time Complexity: O(n)
     * Space Complexity: O(k), where k is number of unique characters.
     */
    public static int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> lastSeen = new HashMap<>();
        int maxLength = 0;
        int start = 0; // left boundary of sliding window

        // Step 1️⃣: Expand window using 'end' pointer
        for (int end = 0; end < s.length(); end++) {
            char current = s.charAt(end);

            // Step 2️⃣: If character seen before, move start pointer
            if (lastSeen.containsKey(current)) {
                // Jump start to one position after the last occurrence
                start = Math.max(start, lastSeen.get(current) + 1);
            }

            // Step 3️⃣: Update the latest index of the current character
            lastSeen.put(current, end);

            // Step 4️⃣: Update maximum length
            maxLength = Math.max(maxLength, end - start + 1);
        }

        return maxLength;
    }
}

