
import java.util.*;

public class R1164 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] cust = new int[n][2];
        for (int i = 0; i < n; i++) {
            int avi = sc.nextInt();
            int dept = sc.nextInt();
            cust[i][0] = avi;
            cust[i][1] = dept;
        }
        int[][] customer = new int[n][3];
        for (int i = 0; i < n; i++) {
            customer[i][0] = cust[i][0];
            customer[i][1] = cust[i][1];
            customer[i][2] = i + 1; // original index
        }
        Arrays.sort(customer, (a, b) -> a[0] - b[0]);
        PriorityQueue<int[]> pq = new PriorityQueue<>(
                (a, b) -> Integer.compare(a[0], b[0]));
        int[] ans = new int[n + 1];
        int rooms = 0;
        for (int i = 0; i < n; i++) {
            int arrival = customer[i][0];
            int departure = customer[i][1];
            int originalIndex = customer[i][2];
            if (!pq.isEmpty() && pq.peek()[0] < arrival) {
                int[] room = pq.poll();
                int roomN = room[1];
                ans[originalIndex] = roomN;
                pq.add(new int[] { departure, roomN });
            } else {
                rooms++;
                ans[originalIndex] = rooms;

                pq.add(new int[] { departure, rooms });
            }
        }
        // Output
        System.out.println(rooms);

        for (int i = 1; i <= n; i++) {
            System.out.print(ans[i] + " ");
        }
    }
}
