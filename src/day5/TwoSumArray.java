package day5;


//Two Sum 2 - Input Array Is Sorted || Two Pointers ||
public class TwoSumArray {
    public static void main(String[] args) {

    }
  static int[]  twoSumArray(int[] arr, int target){
        int n = arr.length;
        int i=0, j=n-1;
        int[] ans  = new int[2];
        while (i < j){
           int front = arr[i];
           int back = arr[j];
            if (front+back==target){
                ans[0]=i+1;
                ans[1]=j+1;
            break;
            }
           else if (front+back< target){
               j--;
            }else i++;
        }
        return arr;
    }
}
