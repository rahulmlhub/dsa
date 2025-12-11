package day7;


import java.util.*;

public class SubstringWithConcatenationOfAllWords {

    public static void main(String[] args) {
        String s = "barfoothefoobarman";
        String[] words = {"foo", "bar"};
        System.out.println("Starting indices: " + findSubstring(s, words));
    }

    /**
     * Finds all starting indices where the substring is a concatenation of all given words.
     *
     * Approach:
     * ----------
     * 1️⃣ Create a frequency map (wordCount) for the input words.
     * 2️⃣ Each word has the same length -> let's call it wordLen.
     * 3️⃣ Use a sliding window of total length = wordLen * number of words.
     * 4️⃣ Slide across s, checking each possible substring of that total length.
     * 5️⃣ For each window, split it into chunks of wordLen and count frequencies.
     * 6️⃣ If frequencies match the wordCount map -> record the starting index.
     *
     * Optimization:
     * - Instead of checking from every character, only start at positions 0 to wordLen-1
     *   (because words are fixed size).
     *
     * Time Complexity: O(N * wordLen)
     * Space Complexity: O(N) for HashMaps
     */
    public static List<Integer> findSubstring(String s, String[] words) {
        List<Integer> result = new ArrayList<>();
        if (s == null || s.isEmpty() || words == null || words.length == 0) {
            return result;
        }

        int wordLen = words[0].length();
        int totalWords = words.length;
        int windowSize = wordLen * totalWords;

        // Step 1️⃣: Build word frequency map
        Map<String, Integer> wordCount = new HashMap<>();
        for (String word : words) {
            wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
        }

        // Step 2️⃣: Slide window starting at each position in [0, wordLen)
        for (int i = 0; i < wordLen; i++) {
            int start = i; // Left boundary of window
            int end = i;   // Right boundary of window
            Map<String, Integer> currentCount = new HashMap<>();
            int matchedWords = 0;

            // Step 3️⃣: Slide the window by word length each time
            while (end + wordLen <= s.length()) {
                // Extract current word
                String word = s.substring(end, end + wordLen);
                end += wordLen;

                // Step 4️⃣: If word is valid (exists in wordCount)
                if (wordCount.containsKey(word)) {
                    currentCount.put(word, currentCount.getOrDefault(word, 0) + 1);

                    // If word frequency within allowed limit
                    if (currentCount.get(word).equals(wordCount.get(word))) {
                        matchedWords++;
                    }

                    // If count exceeds, shrink window from left
                    while (currentCount.get(word) > wordCount.get(word)) {
                        String leftWord = s.substring(start, start + wordLen);
                        start += wordLen;

                        // Decrease frequency and adjust matchedWords if needed
                        if (currentCount.get(leftWord).equals(wordCount.get(leftWord))) {
                            matchedWords--;
                        }
                        currentCount.put(leftWord, currentCount.get(leftWord) - 1);
                    }

                    // If all words matched, record index
                    if (matchedWords == wordCount.size()) {
                        result.add(start);
                    }
                } else {
                    // Step 5️⃣: Reset window if invalid word found
                    currentCount.clear();
                    matchedWords = 0;
                    start = end;
                }
            }
        }

        return result;
    }
}

