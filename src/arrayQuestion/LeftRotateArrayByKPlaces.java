package arrayQuestion;

//Input: nums = [1, 2, 3, 4, 5, 6], k = 2
//Output: nums = [3, 4, 5, 6, 1, 2]
//Explanation:
//rotate 1 step to the left: [2, 3, 4, 5, 6, 1]
//rotate 2 steps to the left: [3, 4, 5, 6, 1, 2]

public class LeftRotateArrayByKPlaces {

    public static void main(String[] args) {
        int[] nums ={1, 2, 3, 4, 5, 6};
       int k = 2;
       leftRotate(nums, k);
       for (int val : nums){
           System.out.print(val);
       }
    }


    static void leftRotate(int[] arr, int k){
        int n = arr.length;
        if (k> n){
            k= k%n;
        }
//        int[] temp = new int[k];
//        for (int i =0; i< k;i++){
//            temp[i]=arr[i];
//        }
//        for (int i = k; i < arr.length ; i++) {
//            arr[i-k] = arr[i];
//        }
//        for (int i = n-k; i < n; i++) {
//            arr[i]= temp[i-(n-k)];
//        }

//        revers(arr, 0, n-k-1);
//        revers(arr, n-k, n-1);
//        revers(arr, 0, n-1);

        revers(arr, 0, k - 1);
        revers(arr, k, n - 1);
        revers(arr, 0, n - 1);

    }

    static void  revers(int[] nums, int start, int end){
        while (start < end){
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }
}
