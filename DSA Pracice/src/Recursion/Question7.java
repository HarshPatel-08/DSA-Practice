package Recursion;

public class Question7 {
    static void main() {
        System.out.println(sum(2026));
    }
    private static int sum(int digit){
        if(digit==0){
            return 0;
        }

        return digit%10+ sum(digit/10);

    }
}
