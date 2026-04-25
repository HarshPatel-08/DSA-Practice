package string;

public class Q13ReverseWord {
    public static void main(String[] args) {
        String s= "hello i am good";
        String ans = "";
        String reverse ="";
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch!=' '){
                reverse=ch+reverse;
            }else{
                ans+=reverse+" ";
                reverse="";
            }
        }
        ans+=reverse;
        System.out.println(ans);
    }
}
