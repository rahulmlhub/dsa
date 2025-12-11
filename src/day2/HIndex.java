package day2;

import java.util.Arrays;

public class HIndex {
    public static void main(String[] args) {
    int[] citations = {3,0,6,1,5};
    int[] citation = {1,3,1};

        System.out.println(hIndex2(citations));
    }

    static int hIndex(int[] citations) {
        int n = citations.length;
        Arrays.sort(citations);
        for (int i = 0; i < n; i++) {
            if (citations[i]>= n-i){
                return n-i;
            }
        }
        return 0;
    }

    static int hIndex2(int[] citations){
        int n = citations.length;
        int[] bucket = new int[n+1];
//        int count =0;
        for (int i = 0; i <n ; i++) {
            int x = citations[i];
            if (x>=i){
                bucket[n]++;
            }else {
                bucket[x]++;
            }
            
        }

        int count = 0;
        for (int i = n; i >=0 ; i--) {
                count+=bucket[i];
            if (count>= i){
                return i;
            }
        }

        return 0;
    }
}
