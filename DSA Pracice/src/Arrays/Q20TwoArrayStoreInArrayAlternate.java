package Arrays.Array;

import java.util.Arrays;

public class Q20TwoArrayStoreInArrayAlternate {
    public static void main(String[] args) {
        //20. Arr1, arr2 same size -> arr3 alternative
        int [] arr1 = {10,20,30,40};
        int [] arr2 = {50,60,70,80};
        // arr3={10,50,20,60,30,70,40,80};
        int n = arr1.length;
        int [] arr3 = new int[n*2];
        int j=0;
        for(int i=0; i<n;i++){
            arr3[j]=arr1[i];
            j++;
            arr3[j]=arr2[i];
            j++;
        }
        System.out.print(Arrays.toString(arr3));
    }
}
