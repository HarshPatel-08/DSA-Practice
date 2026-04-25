package Recursion;

public class Question3 {
    static void main() {
        System.out.println(sum(5));
    }
    private static int sum(int n){
        if(n==1){
            return 1;
        }
        return n+sum(n-1);
    }
}
