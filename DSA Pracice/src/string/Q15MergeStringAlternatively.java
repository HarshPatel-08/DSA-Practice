package string;

public class Q15MergeStringAlternatively {
    public static void main(String[] args) {
        String s1="Hello";
        String s2="Harsh";
        String ans="";
        for(int i=0;i<s1.length();i++){
            ans+=s1.charAt(i);
            ans+=s2.charAt(i);
        }
        System.out.println(ans);
    }
}
