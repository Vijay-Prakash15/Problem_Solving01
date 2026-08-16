package Digit_Dp;

import java.util.*;

// Given range [L, R]
// Find total number of digit '3' occurrences in this range.
//
// Example:
// [30, 33]
// 30 -> 1
// 31 -> 1
// 32 -> 1
// 33 -> 2
// Answer = 5

public class Count_3 {

    static long[][][] dp = new long[20][2][20];

    static long solve(String s, int idx, int tight, int cnt) {

        // All digits processed
        if (idx == s.length()) {
            return cnt;
        }

        // Already calculated
        if (dp[idx][tight][cnt] != -1) {
            return dp[idx][tight][cnt];
        }

        int limit;

        if (tight == 1) {
            limit = s.charAt(idx) - '0';
        } else {
            limit = 9;
        }

        long ans = 0;

        for (int i = 0; i <= limit; i++) {

            int newCnt = cnt;

            // Current digit is 3
            if (i == 3) {
                newCnt++;
            }

            int newTight = tight;

            if (tight == 1 && i == limit) {
                newTight = 1;
            } else {
                newTight = 0;
            }

            ans += solve(s, idx + 1, newTight, newCnt);
        }

        return dp[idx][tight][cnt] = ans;
    }

    static long count3(long n) {

        if (n <= 0) {
            return 0;
        }

        String s = Long.toString(n);

        // Reset DP
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 2; j++) {
                Arrays.fill(dp[i][j], -1);
            }
        }

        return solve(s, 0, 1, 0);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        long L = sc.nextLong();
        long R = sc.nextLong();

        // Count occurrences from 1 to R
        // minus occurrences from 1 to L-1
        long answer = count3(R) - count3(L - 1);

        System.out.println(answer);

        sc.close();
    }
}