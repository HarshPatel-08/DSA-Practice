package OOPS.Assigment1;

public class Polymorphism {
    // 1. compile time - (method overloading)
    public static void main(String[] args) {
        sum(1,2);
    }
    private static void sum(int a, int b){
        System.out.println(a+b);
    }
    //changing no.of argument.
    private static void sum(int a, int b,int c){
        System.out.println(a+b+c);
    }
    //changing type of argument.
    private static void sum(double a, int b){
        System.out.println(a+b);
    }
    //not possible by changing return type only.
//    private static int sum(int a,int b){
//        return a+b;
//    }
}
