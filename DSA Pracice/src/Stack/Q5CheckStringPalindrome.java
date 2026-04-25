package Stack;

import java.util.Stack;

public class Q5CheckStringPalindrome {
    static void main() {
        String s = "madam";
        if (isPalindrome(s)) {
            System.out.println("palindrome");
        } else {
            System.out.println("not palindrome");
        }
    }

    static boolean isPalindrome(String s) {
        int i = 0, n = s.length();
        Stack<Character> st = new Stack<>();

        for (i = 0; i < n / 2; i++) {
            st.push(s.charAt(i));
        }
        if (n % 2 != 0) {
            i++;
        }
        while (!st.isEmpty() && i < n) {
            if (s.charAt(i) != st.pop()) {
                return false;
            }
            i++;
        }
        return true;
    }
}