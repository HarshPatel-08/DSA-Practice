package Stack;

import java.util.Stack;

public class Q9BalancedParentheses {
    public static void main(String[] args) {
        String s="({})";
        if(isValidParen(s)){
            System.out.println("balance");
        }else{
            System.out.println("not balance");
        }
    }


    private static boolean isValidParen(String s){
        Stack<Character> st= new Stack<>();

        for(int i=0;i<s.length();i++){
            char ch= s.charAt(i);
            if(ch=='('|| ch=='{'||ch=='['){
                st.push(s.charAt(i));
            }else {
                if (st.isEmpty()) {
                    return false;
                }

                    char top = st.peek();
                    if ((top == '(' && ch == ')')||
                            (top == '{' && ch == '}') ||
                            (top == '[' && ch == ']')) {
                        st.pop();
                    }
                    else {
                        return false;
                    }
                }

        }
        return st.isEmpty();
    }
}
