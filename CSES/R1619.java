import java.util.*;

public class R1619 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[][] events = new int[2 * n][2];

        for (int i = 0; i < n; i++) {

            int a = sc.nextInt();
            int b = sc.nextInt();

            // Arrival
            events[2 * i][0] = a;
            events[2 * i][1] = 1;

            // Leaving
            events[2 * i + 1][0] = b;
            events[2 * i + 1][1] = -1;
        }

        // Sort according to time
        Arrays.sort(events, (x, y) -> Integer.compare(x[0], y[0]));

        int curr = 0;
        int ans = 0;

        // Sweep line
        for (int[] event : events) {

            curr += event[1];

            ans = Math.max(ans, curr);
        }

        System.out.println(ans);
    }
}