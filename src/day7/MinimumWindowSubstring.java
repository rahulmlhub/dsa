package day7;


import java.util.HashMap;
import java.util.Map;

public class MinimumWindowSubstring {

    public static void main(String[] args) {
        String s = "ADOBECODEBANC";
        String t = "ABC";
        System.out.println("Minimum window substring: " + minWindow(s, t));
    }

    /**
     * Finds the minimum window substring of 's' that contains all characters of 't'.
     *
     * Approach:
     * ----------
     * 1️⃣ Build a frequency map of all characters in t (need map).
     * 2️⃣ Use two pointers (start, end) to represent a sliding window on s.
     * 3️⃣ Expand 'end' to include characters until all are covered.
     * 4️⃣ Then contract 'start' to minimize the window while still valid.
     * 5️⃣ Keep track of the smallest valid window seen.
     *
     * Time Complexity: O(n)
     * Space Complexity: O(1) → at most 128/256 characters (ASCII)
     */
    public static String minWindow(String s, String t) {
        if (s.length() == 0 || t.length() == 0) return "";

        // Step 1️⃣: Build frequency map for t
        Map<Character, Integer> need = new HashMap<>();
        for (char c : t.toCharArray()) {
            need.put(c, need.getOrDefault(c, 0) + 1);
        }

        // Variables for sliding window
        int required = need.size();  // Number of unique chars needed
        int formed = 0;              // Number of unique chars currently satisfied
        Map<Character, Integer> window = new HashMap<>();

        int left = 0, right = 0;
        int minLen = Integer.MAX_VALUE;
        int minLeft = 0;

        // Step 2️⃣: Expand the window
        while (right < s.length()) {
            char c = s.charAt(right);
            window.put(c, window.getOrDefault(c, 0) + 1);

            // Check if current char frequency satisfies the need
            if (need.containsKey(c) && window.get(c).intValue() == need.get(c).intValue()) {
                formed++;
            }

            // Step 3️⃣: Contract from left while window is valid
            while (left <= right && formed == required) {
                // Update smallest window if found
                if ((right - left + 1) < minLen) {
                    minLen = right - left + 1;
                    minLeft = left;
                }

                // Remove the leftmost char from window
                char leftChar = s.charAt(left);
                window.put(leftChar, window.get(leftChar) - 1);

                // If a needed char is now insufficient, reduce 'formed'
                if (need.containsKey(leftChar) && window.get(leftChar) < need.get(leftChar)) {
                    formed--;
                }

                left++; // shrink window
            }

            // Step 4️⃣: Expand right boundary
            right++;
        }

        // Step 5️⃣: Return the minimum window substring
        return (minLen == Integer.MAX_VALUE) ? "" : s.substring(minLeft, minLeft + minLen);
    }
}
