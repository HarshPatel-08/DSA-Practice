package OOPS.LambdaAndStream.Lambda;

public class First {

    public static void main(String[] args) {
        // without lambda expression
        B a1 = new B() {
            @Override
            public int myMethod1(int a, int b) {
                return a * b;
            }
        };
        System.out.println(a1.myMethod1(2, 3));

        //with lambda expression
        B a2 = (a, b) -> a * b;
        System.out.println(a2.myMethod1(3, 3));
    }
}
@FunctionalInterface
interface B{
    int myMethod1(int a, int b);
}