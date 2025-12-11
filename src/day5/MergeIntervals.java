package day5;

import java.util.Arrays;
import java.util.Comparator;
// Merge Intervals || Merge Overlapping Subintervals ||
public class MergeIntervals {
    public static void main(String[] args) {
        int[][] intervals = {{1,2},{3,6},{8,10},{15,18}};
        int[][] ints = margeIntervals(intervals);
//        System.out.println(Arrays.stream(ints).toArray());
    }

    static int[][] margeIntervals(int[][] intervals){

        Arrays.sort(intervals, Comparator.comparing(a-> a[0]));
        int e=0;
        for (int[] interval : intervals){
            if (interval[0]<= intervals[e][1]){
                intervals[e][1]= Math.max(intervals[e][1], interval[1]);
            }else {
                intervals[++e][0] = interval[0];
                intervals[e][1] = interval[1];
            }
        }
        if (e==intervals.length-1) return intervals;
        return Arrays.copyOfRange(intervals,0,e+1);
    }
}
