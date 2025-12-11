package day1;

public class RemoveElement {
    public static void main(String[] args) {
        int [] nums = {2,3,3,2};
        int val =3;
      int result =   removeElement(nums,val);
        System.out.println(result);
    }

    static int removeElement(int nums[], int val){
        int index = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != val){
                nums[index] = nums[i];
                index++;
            }
        }
        return index;

    }
}
