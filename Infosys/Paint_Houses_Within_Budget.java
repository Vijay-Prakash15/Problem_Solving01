import java.util.*;

public class Paint_Houses_Within_Budget {
    public static int Within_Bud(int C, int B, int[][] cost){
        int N = cost.length;
        // dp[i][j] = minimum cost to paint houses i...N-1
        // if house i is painted with color j
        int[][] dp = new int[N][C];
        //Base Case
        for(int i=0;i<C;i++){
            dp[N-1][i] = cost[N-1][i];
        }
        for(int row=N-2;row>=0;row--){
            for(int col =0;col<C;col++){
                int min = Integer.MAX_VALUE;
                for(int next =0;next<C;next++){
                    if(next != col){
                        min = Math.min(min, dp[row+1][next]);
                    }
                }
                dp[row][col] = cost[row][col] + min;
            }
        }
        //find ans
        int ans = Integer.MAX_VALUE;
        for(int j=0;j<C;j++){
            ans = Math.min(ans, dp[0][j]);
        }
        if(ans > B){
            return -1;
        }
        return ans;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int C = sc.nextInt();
        int B = sc.nextInt();
        int[][] cost= new int[N][N];
        for(int i=0;i<N;i++){
            for(int j=0;j<N;j++){
                cost[i][j] = sc.nextInt();
            }
        }
        int ans = Within_Bud(C, B, cost);
        System.out.println(ans);
    }
}