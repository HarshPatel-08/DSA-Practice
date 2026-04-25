package Stack;

import java.util.Stack;

public class Q12PrefixToPostfixConversion {
    public static void main(String[] args) {
        String s = "*+AB-CD";

        Stack<String> st=new Stack<>();

        for(int i=s.length()-1;i>=0;i--){
            char ch=s.charAt(i);

            if(Character.isLetterOrDigit(ch)){
                st.push(ch+"");
            }
            else{
                String a=st.pop();
                String b=st.pop();
                String exp=a+b+ch;
                st.push(exp);
            }
        }
        System.out.println(st.pop());

    }
}
