import java.util.*;
public class Pair_Sum_Divisible_by_K {
    public static int maxPairsDivisibleByK(int[] nums, int k) {
        int n = nums.length;
        int[] freq = new int[k];
        for(int val : nums){
            int rem = val % k;
            freq[rem]++;
        }
        //i=0;
        int ans = freq[0]/2;
        for(int i=1;i<k-i;i++){
            ans += Math.min(freq[i], freq[k-i]);
        }
        //if k is even
        if (k % 2 == 0) {
            ans += freq[k / 2] / 2;
        }
        return ans;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int t = sc.nextInt();
        System.out.println(maxPairsDivisibleByK(arr,t));
    }
}
