import java.util.Scanner;

class Odometer_Rollover {
    public static int helper(int n) {
        if (n < 10) {
            return n;
        }
        int ans = 0;
        while (n > 0) {
            int temp = n % 10;
            ans += temp;
            n = n / 10;
        }
        return ans;
    }

    public static int[] solve(int N, int S) {
        // Write your solution here
        for (int i = 0; i <= N; i++) {
            int curr = helper(i);
            if (curr == S) {
                return new int[] { 1, i };
            }
        }
        return new int[] { 0, -1 };
    }
    // public static int[] solve(int N, int S) {
    // if (S == 0) return new int[]{1, 0}; // 0 always has digit sum 0

    // int L = String.valueOf(N).length(); // digit count of N
    // int minLen = (S + 8) / 9; // ceil(S/9) = min digits needed

    // if (minLen > L) return new int[]{0, -1}; // impossible even with N's digit
    // count

    // int firstDigit = S - 9 * (minLen - 1); // remainder for the leading digit
    // long candidate = firstDigit;
    // for (int j = 1; j < minLen; j++) {
    // candidate = candidate * 10 + 9; // append 9s
    // }

    // if (minLen < L) {
    // // fewer digits than N => automatically smaller than N
    // return new int[]{1, (int) candidate};
    // } else {
    // // same digit count as N => must check <= N
    // if (candidate <= N) return new int[]{1, (int) candidate};
    // else return new int[]{0, -1};
    // }
    // }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int S = sc.nextInt();

        int[] result = solve(N, S);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < result.length; i++) {
            if (i > 0)
                sb.append(" ");
            sb.append(result[i]);
        }
        System.out.println(sb.toString());
    }
}