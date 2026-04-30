package java8Feature;

import java.util.Optional;

public class OptionalClass {

    public static void main(String[] args) {

        // NullPointerException

        String str= "null";
        System.out.println(str.length());

        // To avoid NullPointerException, we can use Optional class

        Optional<String> optionalStr = Optional.of("java");
        // Check if value is present
        System.out.println(optionalStr.isPresent()); // if value is present, it will return true, otherwise false

        //Get Value
        System.out.println(optionalStr.get()); // it will return the value if present, otherwise it will throw NoSuchElementException

        // empty Optional
        Optional<String> emptyOptional = Optional.empty();
        System.out.println(emptyOptional.orElse("Default"));
        // if value is present, it will return the value, otherwise it will return "Default"
    }
}
