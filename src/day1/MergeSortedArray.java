package day1;

public class MergeSortedArray {

    public static void main(String[] args) {

        int [] num1 = {1,2,3,0,0,0};
        int [] num2= {2,5,6};
    merge(num1,num2,3,3);
        for (int val :num1){
            System.out.println(val);
        }

    }

   static void merge(int[] num1, int[] num2, int m, int n){

        int i = m-1, j= n-1, k = m+n-1;
        while (j>=0){
            if(i>0 && num1[i]>num2[j]){
                num1[k]=num2[i];
                k--;
                i--;
            }else {
                num1[k]=num2[j];
                k--;
                j--;
            }
        }


    }
}
