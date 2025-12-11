package day1;

public class BuyAndSellStock {
    public static void main(String[] args) {

        int[] nums= {7,1,5,3,6,4};
        System.out.println(bestTimeBuyAndSellStock(nums));
    }
    static int bestTimeBuyAndSellStock(int[] nums){
        int n= nums.length;
        int buy = nums[0];
        int profit = 0;

        for (int i = 1; i < n  ; i++) {

            if (nums[i]<buy){
                buy = nums[i];
            } else if (nums[i]- buy > profit) {
                profit = nums[i]-buy;
            }

        }
        return profit;

    }
}
