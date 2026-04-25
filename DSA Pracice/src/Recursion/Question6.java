package Recursion;

public class Question6 {
    static void main() {
        int n=2026;
        if(n==0){
            System.out.println(1);
        }else {
            System.out.println(fun(n));
        }
    }
    private static int fun(int n){
        if(n==0){
            return 0;
        }
        return 1+fun(n/10);
    }
}
