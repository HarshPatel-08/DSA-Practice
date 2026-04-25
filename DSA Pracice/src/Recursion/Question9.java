package Recursion;

public class Question9 {
    static void main() {
        int a=2;
        int b=3;
        System.out.println(product(a,b));
    }
    private static int product(int a,int b){
        if(b==0){
            return 0;
        }
        return a+product(a, b-1);
    }
}
