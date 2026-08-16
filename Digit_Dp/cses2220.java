package Digit_Dp;

import java.util.*;

public class cses2220 {

    static long[][][] dp = new long[20][2][11];

    // prev = previous digit
    // prev = 10 means "no previous digit"
    public static long helper(String s, int idx, int tight, int prev) {

        // All digits processed
        if (idx == s.length()) {
            return 1;
        }

        if (dp[idx][tight][prev] != -1) {
            return dp[idx][tight][prev];
        }

        int limit = (tight == 1)
                ? s.charAt(idx) - '0'
                : 9;

        long ans = 0;

        for (int i = 0; i <= limit; i++) {

            // Adjacent digits same
            if (i == prev) {
                continue;
            }

            int newTight =
                    tight & (i == (s.charAt(idx) - '0') ? 1 : 0);

            ans += helper(
                    s,
                    idx + 1,
                    newTight,
                    i
            );
        }

        return dp[idx][tight][prev] = ans;
    }

    public static long count(long n) {

        if (n < 0) {
            return 0;
        }

        String s = String.valueOf(n);

        // Reset DP
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 2; j++) {
                Arrays.fill(dp[i][j], -1);
            }
        }

        return helper(s, 0, 1, 10);
    }

    public static long solve(long low, long high) {

        return count(high) - count(low - 1);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        long low = sc.nextLong();
        long high = sc.nextLong();

        long ans = solve(low, high);

        System.out.println(ans);

        sc.close();
    }
}