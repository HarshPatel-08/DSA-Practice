package Recursion2;

public class Question2 {
    static void main() {
        String str= "Hello";
        int End=str.length()-1;
        System.out.println(reverse(str,End));
    }
    private static String reverse(String str, int end){
        if(end==0){
            return str.charAt(end)+"";
        }
        return str.charAt(end)+(reverse(str,end-1));
    }
}
