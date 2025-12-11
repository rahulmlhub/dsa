package day5;
import java.util.Arrays;
import java.math.BigInteger;

public class GridUniquePaths {

    public static void main(String[] args) {
        int m = 3, n = 3;

        System.out.println("1️⃣ Recursion: " + uniquePathsRecursive(m, n));
        System.out.println("2️⃣ Memoization: " + uniquePathsMemo(m, n));
        System.out.println("3️⃣ Tabulation: " + uniquePathsTab(m, n));
        System.out.println("4️⃣ Space Optimized: " + uniquePathsSpaceOpt(m, n));
        System.out.println("5️⃣ Combinatorial: " + uniquePathsCombinatorial(m, n));
    }

    // ----------------------------------------------------------------------
    // 1️⃣ PURE RECURSION
    // ----------------------------------------------------------------------
    static int uniquePathsRecursive(int m, int n) {
        return countPathsRec(0, 0, m, n);
    }

    static int countPathsRec(int i, int j, int m, int n) {
        if (i == m - 1 && j == n - 1) return 1;
        if (i >= m || j >= n) return 0;
        return countPathsRec(i + 1, j, m, n) + countPathsRec(i, j + 1, m, n);
    }

    // ----------------------------------------------------------------------
    // 2️⃣ DP + MEMOIZATION
    // ----------------------------------------------------------------------
    static int uniquePathsMemo(int m, int n) {
        int[][] dp = new int[m][n];
        for (int[] row : dp) Arrays.fill(row, -1);
        return countPathsMemo(0, 0, m, n, dp);
    }

    static int countPathsMemo(int i, int j, int m, int n, int[][] dp) {
        if (i == m - 1 && j == n - 1) return 1;
        if (i >= m || j >= n) return 0;
        if (dp[i][j] != -1) return dp[i][j];

        int down = countPathsMemo(i + 1, j, m, n, dp);
        int right = countPathsMemo(i, j + 1, m, n, dp);

        return dp[i][j] = down + right;
    }

    // ----------------------------------------------------------------------
    // 3️⃣ DP TABULATION (BOTTOM-UP)
    // ----------------------------------------------------------------------
    static int uniquePathsTab(int m, int n) {
        int[][] dp = new int[m][n];

        // Base cases: last row and last column
        for (int i = 0; i < m; i++) dp[i][n - 1] = 1;
        for (int j = 0; j < n; j++) dp[m - 1][j] = 1;

        for (int i = m - 2; i >= 0; i--) {
            for (int j = n - 2; j >= 0; j--) {
                dp[i][j] = dp[i + 1][j] + dp[i][j + 1];
            }
        }
        return dp[0][0];
    }

    // ----------------------------------------------------------------------
    // 4️⃣ SPACE OPTIMIZED DP
    // ----------------------------------------------------------------------
    static int uniquePathsSpaceOpt(int m, int n) {
        int[] prev = new int[n];
        Arrays.fill(prev, 1);

        for (int i = m - 2; i >= 0; i--) {
            int[] curr = new int[n];
            curr[n - 1] = 1;
            for (int j = n - 2; j >= 0; j--) {
                curr[j] = curr[j + 1] + prev[j];
            }
            prev = curr;
        }
        return prev[0];
    }

    // ----------------------------------------------------------------------
    // 5️⃣ COMBINATORIAL FORMULA
    // Formula: C(m+n-2, m-1) = (m+n-2)! / ((m-1)! * (n-1)!)
    // ----------------------------------------------------------------------
    static BigInteger uniquePathsCombinatorial(int m, int n) {
        int totalMoves = m + n - 2;
        int downMoves = m - 1;

        return factorial(totalMoves)
                .divide(factorial(downMoves).multiply(factorial(totalMoves - downMoves)));
    }

    static BigInteger factorial(int num) {
        BigInteger res = BigInteger.ONE;
        for (int i = 2; i <= num; i++) {
            res = res.multiply(BigInteger.valueOf(i));
        }
        return res;
    }
}

