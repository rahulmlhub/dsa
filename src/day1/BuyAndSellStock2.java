package day1;

public class BuyAndSellStock2 {

    public static void main(String[] args) {

        int[] nums= {7,1,5,3,6,4};
        System.out.println(buyAndSellStock2(nums));
    }

    static int  buyAndSellStock(int [] nums){
        int profit =0;
        int buy = nums[0];
        int n = nums.length;
        for (int i = 1; i < n; i++) {
            if (nums[i] > buy){
                profit+= nums[i]-buy;
            }
            buy= nums[i];
        }

        return profit;
    }

    // WITHOUT USING BUY

    static int  buyAndSellStock2(int [] nums){
        int profit =0;
//        int buy = nums[0];
        int n = nums.length;
        for (int i = 1; i < n; i++) {
            if (nums[i] > nums[i-1]){
                profit+= nums[i]-nums[i-1];
            }
//            buy= nums[i];
        }

        return profit;
    }

}


