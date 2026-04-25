package Recursion;

public class Question11 {
    static void main() {
        int n=17;
        if(func(n,2)){
            System.out.println("true");
        }else{
            System.out.println("false");
        }
    }

    private static boolean func(int n, int i) {
        if (n <= 1) return false;
        if (i * i >= n) return true;
        if (n % i == 0) return false;
        return func(n, i + 1);
    }
}
