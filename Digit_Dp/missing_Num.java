package Digit_Dp;
import java.util.Scanner;

//cses 1083
public class missing_Num {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long sum = 0;
        for(int i=0;i<n-1;i++){
            int x = sc.nextInt();
            sum += x;
        }
        long actual = (long) n * (n+1)/2;
        System.out.println(actual - sum);
    }
}
