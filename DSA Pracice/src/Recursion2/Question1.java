package Recursion2;

public class Question1 {
    static void main() {
        String str= "nitin";
        int left=0;
        int right=str.length()-1;
        if(palindrome(str,left,right)==1){
            System.out.println("true");
        }else{
            System.out.println("false");
        }
    }
    private static int palindrome(String str,int s,int e){
        if(s>=e){
            return 1;
        }
        if(str.charAt(s)!=str.charAt(e)){
            return 0;
        }
        return palindrome(str,s+1,e-1);
    }
}
