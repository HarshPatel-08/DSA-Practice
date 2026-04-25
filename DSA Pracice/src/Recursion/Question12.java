package Recursion;

public class Question12 {
    static void main() {
        System.out.println(Fibonacci(5));
    }
    private static int Fibonacci(int n){
        if(n==1){
            return 1;
        }
        if(n==0){
            return 0;
        }
        return Fibonacci(n-1)+ Fibonacci(n-2);
    }
}
