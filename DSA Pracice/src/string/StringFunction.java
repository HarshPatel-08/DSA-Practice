package string;

import java.util.Arrays;

public class StringFunction {
    public static void main(String[] args) {
        String str1 = new String("h1ar1sh");


        //length function
        System.out.println("Length function :");
        System.out.println(str1.length());

        //charAt function
        System.out.println("CharAt function :");
        System.out.println(str1.charAt(0));

        //split function
        System.out.println("split function:");
        System.out.println(Arrays.toString(str1.split("1", 10)));

        //ToCharArray
        System.out.println("ToCharArray function:");
        char [] s1= str1.toCharArray();
        System.out.println(Arrays.toString(s1));


        //trim
        System.out.println("trim function:");
        String s2=new String("         h a r s h          ");
        System.out.println(s2.trim());

        //intern
        System.out.println("intern function:");
        String str2=new String("harsh").intern();
        String str4=new String("harsh").intern();
        System.out.println(str4==str2);

        //concat
        System.out.println("concat function:");
        String s4 = new String(" patel");
        System.out.println(str2.concat(s4));

        //substring
        System.out.println("substring function:");
        String h= new String("hello good Morning");
        System.out.println(h.substring(5,10));

        //isEmpty
        System.out.println("isEmpty function:");
        String o="";
        String m="h2a3r4sh";
        System.out.println(o.isEmpty());
        System.out.println(m.isEmpty());

        //replaceAll
        System.out.println("replaceAll function:");
        System.out.println(m.replaceAll("[^A-Za-z]",""));

        //startsWith
        System.out.println("startWith function:");
        System.out.println(m.startsWith("h"));
        System.out.println(m.startsWith("a"));
        System.out.println(m.startsWith("1"));

        //endsWith
        System.out.println("endsWith function:");
        System.out.println(m.endsWith("h"));
        System.out.println(m.endsWith("s"));

        //toLowerCase
        System.out.println("toLowerCase function: ");
        String lower= new String("HELLO");
        System.out.println(lower.toLowerCase());

        //toUpperCase
        System.out.println("toUpperCase function:");
        String upper=new String("hello");
        System.out.println(upper.toUpperCase());

        //contains
        System.out.println("contains function:");
        System.out.println(str1.contains("h"));
        System.out.println(str1.contains("i"));

        //equals
        System.out.println("equals function:");
        System.out.println(str1.equals(str2));
        System.out.println(str4.equals(str2));

        //indexOf
        System.out.println("indexOf function:");
        String index= new String("Hi i am learning DSA");
        //str
        System.out.println(index.indexOf("DSA"));
        //str and fromIndex
        System.out.println(index.indexOf("am",2));
        //char
        System.out.println(index.indexOf("a"));
        //char and fromIndex
        System.out.println(index.indexOf("a",6));
    }
}
