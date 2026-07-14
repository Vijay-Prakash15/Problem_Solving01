
import java.util.Arrays;
import java.util.Scanner;

public class Maximum_Score_Wherever {

    static long[][][] dp;
    static int[] arr;
    static int N, K;

    public static long helper(int i, int PickCnt, int bonus) {
        if (i == N) {
            return 0;
        }
        if (dp[i][PickCnt][bonus] != -1) {
            return dp[i][PickCnt][bonus];
        }
        // Option 1 : Skip
        long skip = helper(i + 1, PickCnt, bonus);

        //Option 2 : Pick
        long curr = (bonus == 1) ? 2L * arr[i] : arr[i];

        int newPick = PickCnt + 1;

        // Current pick becomes trigger?
        int nextBonus = (newPick % K == 0) ? 1 : 0;
        long pick = curr + helper(i + 1, newPick, nextBonus);

        return dp[i][PickCnt][bonus] = Math.max(skip, pick);
    }

    public static long maximumScore(int[] nums, int k) {

        arr = nums;
        K = k;
        N = nums.length;

        dp = new long[N + 1][N + 1][2];

        for (long[][] x : dp) {
            for (long[] y : x) {
                Arrays.fill(y, -1);
            }
        }

        return helper(0, 0, 0);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int K = sc.nextInt();
        int[] arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }
        long Maximum_Score = maximumScore(arr, K);
        System.out.print(Maximum_Score);
    }
}
