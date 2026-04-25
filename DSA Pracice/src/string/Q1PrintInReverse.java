package string;

public class Q1PrintInReverse {
    public static void main(String[] args) {
        String s1=new String("Hello Good Morning");
        for(int i=s1.length()-1;i>=0;i--){
            System.out.print(s1.charAt(i));
        }
    }
}
