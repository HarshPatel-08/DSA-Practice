package OOPS.LambdaAndStream.Lambda;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Functional_Interface {

    public static void main(String[] args) {

        //Consumer -> input but no output

        System.out.println("---------------Consumer--------------");
        Consumer<String> print = s -> System.out.println(s);
        print.accept("Hello World");

        // Predicate -> input and output is boolean

        System.out.println("---------------Predicate--------------");
        Predicate<String> isEvenLength = s -> s.length() % 2 == 0;
        System.out.println(isEvenLength.test("Hello"));
         System.out.println(isEvenLength.test("Hello!"));

        System.out.println("---------------Function--------------");
         // Function -> input and output is any type
        Function<String,Integer> length = s -> s.length();
        System.out.println(length.apply("Hello"));

        System.out.println("---------------Supplier---------------");
        //Supplier -> no input but output is any type
        Supplier<String> getHello = ()->"hello";
        System.out.println(getHello.get());

    }
}
