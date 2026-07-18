
import java.util.Arrays;
import java.util.Scanner;

public class min_Cost_to_Ass {
     public static int minimumCost(int N, int[] A, int[] B) {
        int n = A.length;
        int[][] costs = new int[n][2];
        for(int i=0;i<n;i++){
            costs[i][0] = A[i];
            costs[i][1] = Math.min(A[i], B[i]) + B[i];
        }
        Arrays.sort(costs, (a, b) -> (a[0] - a[1]) - (b[0] - b[1]));

        long ans = 0;

        for (int i = 0; i < N; i++) {
            ans += costs[i][0];
        }

        for (int i = N; i < 2 * N; i++) {
            ans += costs[i][1];
        }

        return (int)ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        int[] A = new int[2 * N];
        int[] B = new int[2 * N];

        for (int i = 0; i < 2 * N; i++) {
            A[i] = sc.nextInt();
        }
        for (int i = 0; i < 2 * N; i++) {
            B[i] = sc.nextInt();
        }

        System.out.println(minimumCost(N, A, B));
    }
}
