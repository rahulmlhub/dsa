package arrayQuestion;

public class MaximumConsecutiveOnes {

    public static void main(String[] args) {
        int[] num = {1, 1, 0, 0, 1, 1, 1, 0};
        int[] num1= {0, 0, 0, 0, 0, 0, 0, 0};

        System.out.println(findMaxConsecutiveOnes(num1));
    }
    public static int findMaxConsecutiveOnes(int[] nums) {

        int count=0;
        int countM = 0;

        for (int i : nums){
            if (i != 0){
                count++;
                countM = Math.max(countM, count);

            } else {
                count =0;
            }
        }
    return countM;
    }
}
