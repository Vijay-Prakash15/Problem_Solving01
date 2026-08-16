import java.util.*;

class decodeString {
    static int MOD = 1000000007;
    static int[] dp;
    public static int helper(String s, int i){
        int n = s.length();
        if(i == n){
            return  1;
        }
        if(s.charAt(i) == '0'){
            return  0;
        }
        if(dp[i] != -1){
            return dp[i];
        }
        //take 1
        int ways = helper(s, i+1) % MOD;
        //take 2
        if(i+1 < n){
            int num = (s.charAt(i) - '0') * 10 + (s.charAt(i+1) - '0');
            if(num >= 10 && num <= 26 && num % 2 == 0){
                ways = (ways + helper(s, i + 2)) % MOD;
            }
        }
        return dp[i] = ways;
    }

    public static int solve(String s) {
        // Write your solution here
        int n = s.length();
        dp = new int[n];
        Arrays.fill(dp, -1);
        return helper(s, 0);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        int result = solve(s);

        System.out.println(result);
    }
}