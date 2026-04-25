package Stack;

import java.util.Stack;

public class Q11PostfixToInfixConversion {
    public static void main(String[] args) {
        String s="AB+CD-*";
        System.out.println(postfixToInfix(s));

    }
    public static String postfixToInfix(String s){
        Stack<String> st=new Stack<>();

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);

            if(Character.isLetterOrDigit(ch)){
                st.push(ch+"");
            }
            else{
                String a=st.pop();
                String b=st.pop();
                String exp="("+b+ch+a+")";
                st.push(exp);
            }
        }
        return st.pop();
    }
}
