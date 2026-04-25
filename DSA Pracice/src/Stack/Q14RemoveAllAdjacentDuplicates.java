package Stack;

import java.util.Queue;
import java.util.Stack;

public class Q14RemoveAllAdjacentDuplicates {
   static void main() {
       String s = "abbaca";
       RemoveAllAdjacent(s);


   }
    static void RemoveAllAdjacent(String s){
       Stack<Character> st= new Stack<>();

       for(int i=0;i<s.length();i++){
           char ch=s.charAt(i);

           if(!st.isEmpty()&&ch==st.peek()){
               st.pop();
           }else{
               st.push(ch);
           }
       }
       String ans="";
       while (!st.isEmpty()){
           ans=st.pop()+ans;
       }
        System.out.println(ans);
   }
}
