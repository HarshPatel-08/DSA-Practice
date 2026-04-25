package string;

public class Q9RemoveVowels {
    public static void main(String[] args) {
        String s= "hello i am good";
        String ans="";

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (!(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u' ||
                    ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U')) {

                ans = ans + ch;
            }
        }

        System.out.println(ans);

//        String result = s.replaceAll("[aeiouAEIOU]","");
//        System.out.println(result);
    }
}
