package day5;

public class FindDuplicate {
    public static void main(String[] args) {

    }
    static int findDuplicate(int[] nums){
        int slow = nums[0];
        int fast = nums[0];

        while (true){
            slow = nums[slow];
            fast = nums[nums[fast]];
            if (slow==fast){
                break;
            }
        }
        int slow2 = nums[0];
        while (slow2 != slow){
            slow = nums[slow];
            slow2 = nums[slow];
        }
        return slow;
    }
}
