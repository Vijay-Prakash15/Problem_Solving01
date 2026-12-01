import java.io.*;
import java.util.*;

class Main {

    static String digits;

    // dp[pos][prevDigit][tight][leadingZero]
    static long[][][][] dp = new long[20][11][2][2];

    static long dfs(int pos, int prevDigit, int tight, int leadingZero) {

        // All digits processed
        if (pos == digits.length()) {
            return 1;
        }

        if (dp[pos][prevDigit][tight][leadingZero] != -1) {
            return dp[pos][prevDigit][tight][leadingZero];
        }

        long ans = 0;

        int limit = 9;

        if (tight == 1) {
            limit = digits.charAt(pos) - '0';
        }

        for (int d = 0; d <= limit; d++) {

            // If number has started,
            // adjacent equal digits are not allowed
            if (leadingZero == 0 && d == prevDigit) {
                continue;
            }

            int nextTight = 0;

            if (tight == 1 && d == limit) {
                nextTight = 1;
            }

            int nextLeadingZero = 0;

            if (leadingZero == 1 && d == 0) {
                nextLeadingZero = 1;
            }

            int nextPrevDigit;

            if (nextLeadingZero == 1) {
                nextPrevDigit = 10;
            } else {
                nextPrevDigit = d;
            }

            ans += dfs(
                pos + 1,
                nextPrevDigit,
                nextTight,
                nextLeadingZero
            );
        }

        return dp[pos][prevDigit][tight][leadingZero] = ans;
    }

    static long countUpTo(long x) {

        if (x < 0) {
            return 0;
        }

        digits = Long.toString(x);

        // Fill DP with -1
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 11; j++) {
                for (int k = 0; k < 2; k++) {
                    Arrays.fill(dp[i][j][k], -1);
                }
            }
        }

        return dfs(0, 10, 1, 1);
    }

    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );

        StringTokenizer st = new StringTokenizer(br.readLine());

        long a = Long.parseLong(st.nextToken());
        long b = Long.parseLong(st.nextToken());

        long ans = countUpTo(b) - countUpTo(a - 1);

        System.out.println(ans);
    }
}