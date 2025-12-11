package arrayQuestion;

import java.util.ArrayList;
import java.util.List;

public class Intersection {

    public static void main(String[] args) {

        int[] arr1 = {1, 2, 4, 5, 5};
        int[] arr2 = {2, 3, 5, 6};

        int[] result = intersectionFromSortedArray(arr1, arr2);

        for (int num : result) {
            System.out.print(num + " ");
        }
    }
    static int[] intersectionFromSortedArray(int[] arr1, int[] arr2) {
        int n1 = arr1.length;
        int n2 = arr2.length;
        int i=0,j=0;
       List<Integer> list = new ArrayList<>();

       while (i< n1 && j < n2){
           if (arr1[i]< arr2[j]){
               i++;

           }else if (arr2[j]< arr1[i]  ){
               j++;
           }else {
               list.add(arr2[j]);
               i++;
               j++;
           }
       }
        return list.stream().mapToInt(x-> x).toArray();

    }
}
