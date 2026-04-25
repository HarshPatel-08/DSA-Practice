package string;


public class Q10RemoveAllDigits {
    public static void main(String[] args) {
        String s="Hy1 m2y n12a4m8e i09s ";
//        String ans = s.replaceAll("\\d","");
//        System.out.println(ans);
        String ans="";

        for(int i=0;i<s.length();i++){
            if(s.charAt(i)>'0'&&s.charAt(i)>'9'){
                ans+=s.charAt(i);
            }else if(s.charAt(i)==' '){
                ans+=" ";
            }
        }
        System.out.println(ans);


    }
}
