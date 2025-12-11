package day3;

public class ReverseStringWord {

    public static void main(String[] args) {
        String str = "  the sky  is blue  ";
        System.out.println(reverseStringWords3(str)); // using split()
        System.out.println(reverseStringWords2(str)); // in-place method
    }

    // ✅ Approach 1: Simple using split()
    public static String reverseStringWords3(String str) {
        str = str.trim();
        String[] split = str.split("\\s+");
        StringBuilder sb = new StringBuilder();

        for (int i = split.length - 1; i >= 0; i--) {
            sb.append(split[i]);
            if (i > 0) sb.append(" ");
        }
        return sb.toString();
    }

    // ✅ Approach 2: In-place character array reversal (no split)
    static String reverseStringWords2(String str) {
        if (str == null) return null;
        char[] a = str.toCharArray();
        int n = a.length;

        // Step 1: reverse whole array
        reverse(a, 0, n - 1);

        // Step 2: reverse each word
        reverseWords(a, n);

        // Step 3: clean up spaces
        return cleanSpace(a, n);
    }

    // reverse function
    private static void reverse(char[] arr, int i, int j) {
        while (i < j) {
            char t = arr[i];
            arr[i] = arr[j];
            arr[j] = t;
            i++;
            j--;
        }
    }

    // reverse each word in array
    private static void reverseWords(char[] a, int n) {
        int i = 0, j = 0;
        while (i < n) {
            // skip spaces
            while (i < n && a[i] == ' ') i++;
            j = i;
            // move j to end of word
            while (j < n && a[j] != ' ') j++;
            // reverse word from i to j-1
            reverse(a, i, j - 1);
            i = j;
        }
    }

    // clean up multiple spaces and return string
    private static String cleanSpace(char[] a, int n) {
        int i = 0, j = 0;
        while (j < n) {
            // skip spaces
            while (j < n && a[j] == ' ') j++;
            // copy non-space characters
            while (j < n && a[j] != ' ') a[i++] = a[j++];
            // skip extra spaces
            while (j < n && a[j] == ' ') j++;
            // add one space if next word exists
            if (j < n) a[i++] = ' ';
        }
        return new String(a, 0, i);
    }
}
