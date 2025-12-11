package day2;

import java.util.Arrays;

public class ProductOfArrayExceptSelf {

    public static void main(String[] args) {

    }

// BEST APPROACH
  static int[]   productOfArrayExceptSelf3(int[] nums){
        int n = nums.length;
        int[] result = new int[n];

      Arrays.fill(nums,1);
      int curr = 1;
      for (int i = 1; i < n; i++) {
          curr*=nums[i-1];
          result[i]*= curr;   //result[i] = result[i-1]* nums[i-1];
      }

      curr=1;
      for (int i = n-2; i >=1; i--) {
          curr*=nums[i+1];
          result[i]*= curr; //result[i] = result[i+1]* nums[i+1];
      }

      return result;
  }

    static int[] productOfArrayExceptSelf1(int[] nums){
        int n= nums.length;
        int[] result = new int[n];

        for (int i =0; i<n;i++){
            int product =1;
            for (int j = 0; j < n; j++) {
                if (i!=j){
                        product*= nums[j];
                }
            }
            result[i]= product;
        }

        return result;
    }

    static int[] productOfArrayExceptSelf2(int[] nums){
        int n = nums.length;
        int[] result = new int[3];
        int totalProduct =1;
        for (int val : nums){
            totalProduct*= val;
        }
        for (int i = 0; i < n; i++) {
            result[i]= totalProduct/nums[i];
        }

        return result;
    }
}
