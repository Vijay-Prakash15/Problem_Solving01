import java.util.*;

public class R1068 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer> ans = weirdAlgo(n);
        for (int x : ans) {
            System.out.print(x + " ");
        }
    }

    public static ArrayList<Integer> weirdAlgo(int n) {
        ArrayList<Integer> ans = new ArrayList<>();
        ans.add(n);
        while (n > 1) {
            if (n % 2 == 0) {
                n = n / 2;
                ans.add(n);
            } else {
                n = n * 3 + 1;
                ans.add(n);
            }
        }
        return ans;
    }
}
