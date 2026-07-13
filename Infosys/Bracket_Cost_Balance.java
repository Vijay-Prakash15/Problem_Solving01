import java.util.*;

public class Bracket_Cost_Balance{
    static int BalancePara2(String s, int a, int b){
        int n = s.length();
        int open = 0;
        int cost = 0;
        for(char ch : s.toCharArray()){
            if(ch == '('){
                open++;
            }
            else{
                if(open > 0){
                    open--;
                }
                else{
                    cost += a;
                }
            }
        }
        cost += open * b;
        return cost;
    }

    public static int BalancePara(String s, int a, int b) {
        Stack<Character> st = new Stack<>();

        for (char ch : s.toCharArray()) {
            if (ch == '(') {
                st.push(ch);
            } else {
                if (!st.isEmpty() && st.peek() == '(') {
                    st.pop();
                } else {
                    st.push(ch);
                }
            }
        }

        int ans = 0;

        while (!st.isEmpty()) {
            char ch = st.pop();
            if (ch == '(') {
                ans += b;   // Need ')' to balance
            } else {
                ans += a;   // Need '(' to balance
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // First line
        String s = sc.nextLine();

        // Second line
        int a = Integer.parseInt(sc.nextLine());

        // Third line
        int b = Integer.parseInt(sc.nextLine());

        System.out.println(BalancePara(s, a, b));
    }
}