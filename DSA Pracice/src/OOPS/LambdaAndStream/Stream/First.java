package OOPS.LambdaAndStream.Stream;

import java.util.List;
import java.util.stream.Collectors;

public class First {

    public static void main(String[] args) {
        //Filter -> It is used to filter the elements of a stream based on a given condition. It takes a predicate (a function that returns a boolean) as an argument and returns a new stream that contains only the elements that satisfy the condition.

        List<Integer> list = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<Integer> evenNumbers= list.stream()
                .filter(n->n%2==0)
                .collect(Collectors.toList());
        System.out.println(evenNumbers);

        //Map -> It is used to transform the elements of a stream by applying a given function to each element. It takes a function as an argument and returns a new stream that contains the transformed elements.

        List<String> list1 = List.of("apple", "banana", "cherry");
        List<String> upperCaseList=list1.stream()
                .map(String::toUpperCase)
                        .collect(Collectors.toList());
        System.out.println(upperCaseList);

        //sorted -> It is used to sort the elements of a stream in natural order or based on a custom comparator. It returns a new stream that contains the sorted elements.

        List<Integer> list2 = List.of(5, 3, 8, 1, 4);
        List<Integer> sortedList=list2.stream()
                .sorted()
                .collect(Collectors.toList());
        System.out.println(sortedList);

        //collect -> It is used to accumulate the elements of a stream into a collection, such as a List, Set, or Map. It takes a Collector as an argument, which defines how the elements should be collected and returned.

        List<String> list3 = List.of("apple", "banana", "cherry");
        String concatenatedString=list3.stream()
                .filter(s->s.contains("a"))
                .collect(Collectors.joining(","));
        System.out.println(concatenatedString);

        //chain -> It is used to combine multiple stream operations together in a fluent and readable way. It allows you to perform multiple operations on a stream without having to create intermediate variables or break the flow of the code.

        List<String> list4 = List.of("apple", "banana", "cherry", "date", "fig", "grape");
        List<String> result=list4.stream()
                .filter(s->s.contains("a"))
                .map(String::toUpperCase)
                .sorted()
                .collect(Collectors.toList());
        System.out.println(result);


    }
}
