package arrayQuestion;

public class RemoveDuplicatesFromSortedArray {
    public static void main(String[] args) {
      int[] nums = {0, 0, 3, 3, 5, 6};
        System.out.println(removeDuplicate(nums));
    }
 static int removeDuplicate(int[] nums){
        int i = 0;
     for (int j = 1; j < nums.length; j++) {
         if (nums[j] != nums[i]){
             nums[i+1]= nums[j];
             i++;
         }
     }
     return i+1;
 }

}
