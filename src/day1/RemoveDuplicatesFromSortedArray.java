package day1;

public class RemoveDuplicatesFromSortedArray {
    public static void main(String[] args) {

        int[] nums = {1,1,2};
        int result = removeDuplicatesFromSortedArray(nums);
        System.out.println(result);
    }

    static int removeDuplicatesFromSortedArray(int[] nums){

        int j=1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != nums[j-1]){
                nums[j]=nums[i];
                j++;
            }
        }
        return j;
    }



    static int removeDuplicatesFromSortedArray2(int[] nums){

        int j=2;
        for (int i = 2; i < nums.length; i++) {
            if (nums[i] != nums[j-2]){
                nums[j]=nums[i];
                j++;
            }
        }
        return j;
    }
}
