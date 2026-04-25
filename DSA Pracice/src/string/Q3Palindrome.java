package string;

public class Q3Palindrome {
    public static void main(String[] args) {
        String s1=new String("nitin");
        int right=s1.length()-1;
        int left=0;
        while(left<right){
            if(s1.charAt(left)!=s1.charAt(right)){
                System.out.println("False");
                return;
            }else{
                left++;
                right--;
            }
        }
        System.out.println("True");
    }
}
