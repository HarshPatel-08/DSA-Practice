package Stack;

import java.util.Stack;

public class Q2PrintStringReverseUsingStack {
    public static void main(String[] args) {
        String s = "hello";
        Stack<Character> st=new Stack<>();
        for (int i = 0; i < s.length(); i++) {
             st.push(s.charAt(i));
        }
        String ans="";
        while (!st.isEmpty()) {
            ans+=st.pop();
        }
        System.out.println(ans);
    }
}

