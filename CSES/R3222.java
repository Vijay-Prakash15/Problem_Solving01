import java.util.*;

public class R3222 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int[] ans = new R3222().DisVal(arr, k);

        for (int val : ans) {
            System.out.println(val);
        }
    }

    public int[] DisVal(int[] arr, int k) {

        int n = arr.length;

        HashMap<Integer, Integer> map = new HashMap<>();

        // First window
        for (int i = 0; i < k; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }

        int[] ans = new int[n - k + 1];

        int j = 0;

        // Distinct elements in first window
        ans[j++] = map.size();

        // Slide window
        for (int i = 1; i <= n - k; i++) {

            // Remove previous element
            int prev = arr[i - 1];

            if (map.get(prev) == 1) {
                map.remove(prev);
            } else {
                map.put(prev, map.get(prev) - 1);
            }

            // Add new element
            int next = arr[i + k - 1];

            map.put(next, map.getOrDefault(next, 0) + 1);

            ans[j++] = map.size();
        }

        return ans;
    }
}