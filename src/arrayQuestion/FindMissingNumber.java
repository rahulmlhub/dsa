package arrayQuestion;

public class FindMissingNumber {
    public static void main(String[] args) {
        int[] num = {1,2,4,5};
        int n =5;
        System.out.println(findMissingNumber(num, n));
    }

    static int findMissingNumber(int[] num, int n){
        int sumN = n * (n+1)/2;
        System.out.println(sumN);
        int sum = 0;

        for (int j : num) {
            sum += j;
        }

        return sumN-sum;
    }
}
