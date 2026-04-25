package Stack;

import java.util.Stack;

public class Q10PrefixToInfixConversion {
    public static void main(String[] args) {
        String s="*+AB-CD";
        System.out.println(prefixToInfix(s));

    }
    public static String prefixToInfix(String s){
        Stack<String> st=new Stack<>();
        for(int i=s.length()-1;i>=0;i--){
            char ch =s.charAt(i);

            if(Character.isLetterOrDigit(ch)){
                st.push(ch+"");
            }
            else {
                String a = st.pop();
                String b = st.pop();
                String exp = "(" + a + ch + b + ")";
                st.push(exp);
            }
        }
        return st.pop();
    }
}
