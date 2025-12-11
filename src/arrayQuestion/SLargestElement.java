package arrayQuestion;

public class SLargestElement {
    public static void main(String[] args) {
        int[] arr = {3,2,1,5,4};
        System.out.println(sLargestElement(arr));
    }

    static  int sLargestElement(int[] arr){
        int largest= arr[0];
        int sLargest=-1;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i]> largest){
                sLargest = largest;
                largest= arr[i];
            }else if(arr[i] < largest && sLargest < arr[i]) {
                sLargest = arr[i];

            }
        }
        return sLargest;
    }
}
