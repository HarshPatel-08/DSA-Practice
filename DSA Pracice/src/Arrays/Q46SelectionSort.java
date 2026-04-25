package Arrays;

import java.util.Arrays;

public class Q46SelectionSort {

    public static void main(String[] args) {
        //selection sort
        int[] arr = {2, 1, 3, 7, 4, 6, 5};
        for (int i = 0; i < arr.length - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[i]) {
                    minIdx = j;
                }
            }
            if (i != minIdx) {
                int temp = arr[minIdx];
                arr[minIdx] = arr[i];
                arr[i] = temp;
            }
        }
        System.out.print(Arrays.toString(arr));
    }
}
