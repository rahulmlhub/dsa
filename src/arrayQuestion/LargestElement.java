package arrayQuestion;

public class LargestElement {
    public static void main(String[] args) {
    int[] arr = {3,2,1,5,4};
        System.out.println(largestElement(arr));
    }

    static  int largestElement(int[] arr){
        int n = arr.length;
        int largest= arr[0];
        for (int i = 1; i < n; i++) {
            if (arr[i] > largest){
                largest = arr[i];
            }
        }
        return largest;
    }
}
