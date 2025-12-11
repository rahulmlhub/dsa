package day1;


import java.util.HashMap;
import java.util.Map;

//Majority Element (N/2)
public class MajorityElement {

    public static void main(String[] args) {

        int[] num = {2,2,1,1,2,2,2};
        System.out.println(majorityElement2(num));
    }

    static int majorityElement(int [] nums){
        int n= nums.length;
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(nums[i])){
                int count = map.get(nums[i]);
                map.put(nums[i], count+1);
            }else {
                map.put(nums[i], 1);
            }
        }
        for (Map.Entry<Integer, Integer> entry : map.entrySet()){
            if (entry.getValue() > n/2) return entry.getKey();
        }
        return 0;
    }


//    Moore Voting Algorithm

//    Steps (Algorithm)
//    Let’s say the input array is nums.
//            Initialize
//    int candidate = -1;
//    int count = 0;
//    Find a candidate
//    Iterate through each number in nums:
//    If count == 0, set candidate = num
//    If num == candidate, increment count
//    Else, decrement count
//    Verify the candidate
//    The first pass gives a potential candidate.
//    You must verify that it actually appears more than n/2 times.

    static int majorityElement2(int[] nums){
        int count=0;
        int candi = 0;
        for (int num : nums){
            if (count==0){
                candi = num;
            }
            if(num==candi){
                count++;
            }else count--;
        }

        return candi;
    }

}
