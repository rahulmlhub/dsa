package arrayQuestion;

//Input: nums = [0, 1, 4, 0, 5, 2]
//Output: [1, 4, 5, 2, 0, 0]
public class MoveZerosToEnd {

    public static void main(String[] args) {
        int[] nums = {0, 1, 4, 0, 5, 2};
        moveZeros(nums);
        for (int val : nums){
            System.out.print(val);
        }
    }

    static void moveZeros(int[] arr){
        int n = arr.length;
        int j=0;
        for (int i = 0; i < n; i++) {
            if (arr[i]!=0){
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                j++;
            }
        }
    }
}
