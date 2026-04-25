package Recursion;

public class Question2 {
    static void main() {
        System.out.println(fun(5));
    }
    private static int fun(int n){
        if(n==1){
            return 1;
        }
        return n*fun(n-1);
    }
}
