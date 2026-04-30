package java8Feature;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ForEach {

    public static void main(String[] args) {

        List<String> list = Arrays.asList("Java", "Python", "C++", "JavaScript");

        // before java 8
        for(String str : list){
            System.out.println(str);
        }

        // new way to iterate over list

        // after java 8
        // lambda expression
        list.forEach(str-> System.out.println(str));

        // method reference
        list.forEach(System.out::println);
    }
}
