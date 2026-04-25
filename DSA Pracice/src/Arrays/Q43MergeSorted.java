package Arrays.Array;

import java.util.Arrays;

public class Q43MergeSorted {
    public static void main(String[] args) {
        int[] a1 = {2, 8, 16, 33, 45, 50};
        int[] a2 = {1, 15, 20, 30, 80};
        int n1 = a1.length;
        int n2 = a2.length;
        int[] a3 = new int[n1 + n2];
        int i = 0;
        int k = 0;
        int j = 0;
        while (i < n1 && j < n2) {
            if (a1[i] < a2[j]) {
                a3[k] = a1[i];
                i++;
                k++;
            } else {
                a3[k] = a2[j];
                k++;
                j++;
            }
        }
        while (i < n1) {
            a3[k] = a1[i];
            i++;
            k++;
        }
        while (j < n2) {
            a3[k] = a2[j];
            k++;
            j++;
        }
        System.out.print(Arrays.toString(a3));
    }
}
