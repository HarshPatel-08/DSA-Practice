package string;

public class Q6UpdateString {
    public static void main(String[] args) {
        String s1=new String("Hi i am String");
        String ans="";
        for(int i=0;i<s1.length();i++){
            if(s1.charAt(i)=='i'){
                ans+='a';
            }else {
                ans += s1.charAt(i);
            }
        }
        System.out.println(ans);
    }
}
