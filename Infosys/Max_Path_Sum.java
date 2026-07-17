import java.util.*;

public class Max_Path_Sum {

    static int NEG = Integer.MIN_VALUE;
    static Integer[][] dp;

    public static int helper(int row, int col, int[][] grid) {

        int n = grid.length;
        int m = grid[0].length;

        // Out of bounds
        if (row >= n || col >= m) {
            return NEG;
        }

        // Destination reached
        if (row == n - 1 && col == m - 1) {
            return grid[row][col];
        }

        // Memoization
        if (dp[row][col] != null) {
            return dp[row][col];
        }

        int ans = NEG;

        // Move Down (always allowed)
        int down = helper(row + 1, col, grid);
        if (down != NEG) {
            ans = Math.max(ans, grid[row][col] + down);
        }

        // Move Right (only if current < right)
        if (col + 1 < m && grid[row][col] < grid[row][col + 1]) {
            int right = helper(row, col + 1, grid);
            if (right != NEG) {
                ans = Math.max(ans, grid[row][col] + right);
            }
        }

        return dp[row][col] = ans;
    }
    public static int maximumPathSum2(int[][] grid) {

        int n = grid.length;
        int m = grid[0].length;

        int[][] dp = new int[n][m];

        // Initialize all cells as impossible
        for (int i = 0; i < n; i++) {
            Arrays.fill(dp[i], NEG);
        }

        // Destination
        dp[n - 1][m - 1] = grid[n - 1][m - 1];

        // Fill from bottom-right to top-left
        for (int i = n - 1; i >= 0; i--) {
            for (int j = m - 1; j >= 0; j--) {

                if (i == n - 1 && j == m - 1)
                    continue;

                // Down move (always allowed)
                if (i + 1 < n && dp[i + 1][j] != NEG) {
                    dp[i][j] = Math.max(dp[i][j],
                            grid[i][j] + dp[i + 1][j]);
                }

                // Right move (only if current < right)
                if (j + 1 < m &&
                        grid[i][j] < grid[i][j + 1] &&
                        dp[i][j + 1] != NEG) {

                    dp[i][j] = Math.max(dp[i][j],
                            grid[i][j] + dp[i][j + 1]);
                }
            }
        }

        return dp[0][0] == NEG ? -1 : dp[0][0];
    }

    public static int maximumPathSum(int[][] grid) {

        int n = grid.length;
        int m = grid[0].length;

        dp = new Integer[n][m];

        int ans = helper(0, 0, grid);

        return ans == NEG ? -1 : ans;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int rows = sc.nextInt();
        int cols = sc.nextInt();

        int[][] grid = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                grid[i][j] = sc.nextInt();
            }
        }

        System.out.println(maximumPathSum(grid));

        sc.close();
    }
}