import java.util.*;

public class MaximumVacationDays {

    public static int maxVacation(int N, int M, int K, int[] arr) {

        int[] days = new int[M+2];
        days[0] = 0;
        for(int i=0;i<N;i++){
            days[i+1] = arr[i];
        }
        days[M+1]= N+1;
        
        int ans = 0;
        for(int left = 1;left<=M-K+1;left++){
            int right = left + K - 1;
            int len = days[right + 1] - days[left - 1] - 1;
            ans = Math.max(ans, len);
        }

        return ans;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int M = sc.nextInt();
        int K = sc.nextInt();

        int[] arr = new int[M];

        for (int i = 0; i < M; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println(maxVacation(N, M, K, arr));
    }
}