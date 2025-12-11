package day4;

import java.util.ArrayList;
import java.util.List;

public class TextJustification {
    public static void main(String[] args) {
        String[] words = {"This", "is", "an", "example", "of", "text", "justification"};
        List<String> justified = fullJustify(words, 16);

        // Print each justified line
        for (String line : justified) {
            System.out.println("|" + line + "|");  // Pipes help visualize spaces
        }
    }

    /**
     * Fully justifies the given words to fit lines of given maxWidth.
     */
    static List<String> fullJustify(String[] words, int maxWidth) {
        List<String> result = new ArrayList<>();
        int i = 0; // current word index

        while (i < words.length) {
            int lineLength = words[i].length(); // length of first word in this line
            int j = i + 1;

            // Find how many words can fit in this line
            // Each extra word adds at least one space before it
            while (j < words.length && lineLength + 1 + words[j].length() <= maxWidth) {
                lineLength += 1 + words[j].length();
                j++;
            }

            // Now words[i...j-1] are part of this line
            int wordCount = j - i;

            // Build the line
            StringBuilder sb = new StringBuilder();

            // If this is the last line OR the line contains only one word,
            // left-justify (normal spacing)
            if (j == words.length || wordCount == 1) {
                for (int k = i; k < j; k++) {
                    sb.append(words[k]);
                    if (k < j - 1) sb.append(" "); // single space between words
                }

                // Fill remaining spaces to the right
                while (sb.length() < maxWidth) {
                    sb.append(" ");
                }
            } else {
                // Calculate total spaces to distribute
                int totalSpaces = maxWidth - (lineLength - (wordCount - 1));
                int spaceBetween = totalSpaces / (wordCount - 1); // minimum spaces
                int extraSpaces = totalSpaces % (wordCount - 1);  // leftover spaces

                for (int k = i; k < j; k++) {
                    sb.append(words[k]);
                    if (k < j - 1) {
                        // Add evenly distributed spaces
                        for (int s = 0; s < spaceBetween; s++) sb.append(" ");
                        // Add one extra space to the leftmost gaps
                        if (extraSpaces > 0) {
                            sb.append(" ");
                            extraSpaces--;
                        }
                    }
                }
            }

            result.add(sb.toString());
            i = j; // move to the next set of words
        }

        return result;
    }
}
