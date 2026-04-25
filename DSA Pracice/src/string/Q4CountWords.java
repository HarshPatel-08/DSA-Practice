package string;

public class Q4CountWords {
    public static void main(String[] args) {
        String s1=new String("Hi i am String");
        int count=1;
        //without split function
        for(int i=0;i<s1.length();i++){
            if(s1.charAt(i)==' ') {
                count++;
            }
        }
        System.out.println(count);
    }
}
