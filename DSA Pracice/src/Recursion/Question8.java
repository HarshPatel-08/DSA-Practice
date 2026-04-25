package Recursion;

public class Question8 {
    static void main() {
        System.out.println(fun(2026,0));
    }
    private static int fun(int n , int rev){
        if(n==0){
            return rev;
        }

        return fun(n/10,rev * 10 + n%10);
    }
}
