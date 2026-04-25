package Stack;

import java.util.Stack;

public class Q13PostfixToPrefixConversion {
    public static void main(String[] args) {
        String s="AB+CD-*";
        System.out.println(PostfixToPrefix(s));
    }
    public static String PostfixToPrefix(String s){
        Stack<String> st=new Stack<>();

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);

            if(Character.isLetterOrDigit(ch)){
                st.push(ch+"");
            }
            else{
                String a=st.pop();
                String b= st.pop();
                String exp=ch+b+a;
                st.push(exp);
            }
        }
        return st.pop();
    }
}
