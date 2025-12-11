package day3;
import java.util.Arrays;
public class Candy {

    public static void main(String[] args) {
        int[] rating = {1,0,2};
        System.out.println(findMinNoOfCandies2(rating));
    }

    static int findMinNoOfCandies2(int[] rating){
        int res=1, peak=0,up=0,down=0;

        for (int i = 1; i < rating.length; i++) {
            int prev = rating[i-1];
            int curr = rating[i];
            if (prev< curr){
                up++;
                down=0;
                peak=up;
                res+=1+up;
            }
            else if (prev==curr){
            up=0;
            down=0;
            peak=0;
            res+=1;
            }else {
                up=0;
                down++;
                res+=1+down;
                if (peak>=down) res--;

            }
        }
        return res;
    }
    static int findMinNoOfCandies(int[] rating){
        int n = rating.length;
      int[] candis = new int[n];
        Arrays.fill(candis,1);
        for (int i = 1; i < n; i++) {
            if (rating[i]>rating[i-1]){
                candis[i]= candis[i-1]+1;
            }
        }
        for (int i= n-2;i>=0;i--){
            if (rating[i+1]<rating[i] &&candis[i+1]>= candis[i]){
                candis[i]=candis[i+1]+1;
            }
        }
        int result = 0;
        for (int val : candis){
            result+=val;
        }
        return result;

    }
}
