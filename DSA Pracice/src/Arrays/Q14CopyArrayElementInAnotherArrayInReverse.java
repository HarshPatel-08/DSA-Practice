package Arrays;

import java.util.Arrays;

public class Q14CopyArrayElementInAnotherArrayInReverse {
//    Copy array element in another array in reverse
public static void main(String[] args) {
    int[] a1 = {11, 20, 32, 10, 66};
    int n = a1.length;
    int[] a2 = new int[n];
    int j = 0;
    for (int i = 1; i < n; i++) {
        a2[j] = a1[n - i];
        j++;

        System.out.println("a1-"+Arrays.toString(a1));}
    System.out.println("a2-"+Arrays.toString(a2));
}
}
