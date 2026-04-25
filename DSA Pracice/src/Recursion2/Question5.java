package Recursion2;

public class Question5 {
    static void main() {
        subset("abc","",0);
    }
    private static void subset(String str,String ans,int i){
        if(i==str.length()){
            System.out.println(ans);
            return;
        }
        subset(str,ans+str.charAt(i),i+1);
        subset(str,ans,i+1);
    }
}
