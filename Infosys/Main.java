public class Main {
    public static void main(String[] args) {
        int[][] grid = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        int result = Max_Path_Sum.maximumPathSum2(grid);
        System.out.println("Maximum Path Sum: " + result);
    }
}
