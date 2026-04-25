package string;

public class Q2ReverseString {
    public static void main(String[] args) {
        String s1=new String("Morning");
        String ans="";
        for(int i=s1.length()-1;i>=0;i--){
            ans=ans + s1.charAt(i);
        }
        System.out.println(ans);
    }
}
