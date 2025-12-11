package arrayQuestion;

public class SingleNumber {

    public static int findSingle(int[] nums) {
        int xor = 0;

        for (int num : nums) {
            xor = xor ^ num;
        }

        return xor;
    }

    public static void main(String[] args) {
        int[] arr = {2, 3, 5, 4, 5, 3, 4};
        System.out.println(findSingle(arr));  // Output: 2
    }
}

