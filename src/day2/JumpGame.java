package day2;


//Jump Game || Greedy Approach || O(n) Time Complexity

//===========Greedy Approach================
//Start with an empty solution set.
//At each step, choose the option that looks best according to some criterion (e.g., minimum cost, maximum value).
//Check if including that option keeps the solution valid.
//Repeat until the goal is reached.
public class JumpGame {

    public static void main(String[] args) {

        int[] nums = {2,3,1,1,4};
        int []num= {3,2,1,0,4};
        System.out.println(jumpGame(num));
    }

    static boolean jumpGame(int[] nums){

        int n = nums.length;
        int goal = nums[n-1];
        for (int i = n-2; i >= 0 ; i--) {
            if (nums[i] + i >= goal) {
                goal = i;
            }
        }

            if (goal==0){
                return true;
            }
        return false;
    }
}
