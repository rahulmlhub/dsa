package day2;


//Jump Game 2 || Greedy Approach || O(n) Time Complexity
public class JumpGame2 {

    public static void main(String[] args) {

        int[] nums = {2,3,1,1,4};
        int []num= {3,2,1,0,4};
        System.out.println(jumpGame(nums));
    }

    static int jumpGame(int[] nums){
        int n= nums.length;
       int ans = 0;
       int farthest = 0;
       int end =0;
        for (int i = 0; i < n-1; i++) {

            farthest = Math.max(farthest, nums[i]+1);
            if (farthest> n-1){
                ans++;
                return ans;
            }

            if (i==end){
                ans++;
                end = farthest;
            }

        }

       return ans;

    }
}
