
import java.util.*;

public class Thumb_Tiredness {

    public static int thumb_Press(String s) {
        int n = s.length();
        int[] press = {
            1, 2, 3, // A B C
            1, 2, 3, // D E F
            1, 2, 3, // G H I
            1, 2, 3, // J K L
            1, 2, 3, // M N O
            1, 2, 3, 4, // P Q R S
            1, 2, 3, // T U V
            1, 2, 3, 4 // W X Y Z
        };
        int ans = 0;
        for(char ch : s.toCharArray()){
            if(ch == ' '){
                ans++;
            }
            else{
                ans += press[ch - 'A'];
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        System.out.print(thumb_Press(s));
    }
}
