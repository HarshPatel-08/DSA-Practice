package OOPS.LambdaAndStream.MethodReference;

import java.util.function.Consumer;
import java.util.function.Function;

public class Method_Reference {

    public static void main(String[] args) {

        // Lambda Expression to static method of class A
        Function<Integer,Integer> f1 = n->A.square(n);
        System.out.println(f1.apply(5));

        // Method Reference to static method of class A
        Function<Integer,Integer> f2 = A::square;
        System.out.println(f2.apply(5));


            // Lambda Expression to instance method of class A
        String message = "hello lambda";
        Consumer<String> c1 = msg->new A().instanceMethod(message);
        c1.accept("hello lambda");

        // Method Reference to instance method of class A
        A a = new A();
        Consumer<String> c2 = a::instanceMethod;
        c2.accept("hello lambda");
    }
}
class A{
    static int square(int n){
        return n*n;
    }
    void instanceMethod(String msg){
        System.out.println(msg);
    }
}