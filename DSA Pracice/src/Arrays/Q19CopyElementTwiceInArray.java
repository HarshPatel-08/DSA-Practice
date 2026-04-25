package Arrays;

import java.util.Arrays;

public class Q19CopyElementTwiceInArray {
    public static void main(String[] args) {
//        Given an array, create another array arr2 with double
//        the size of arr and copy arr element two times in arr2
        int [] arr ={1,2,3,4,5};
        int n = arr.length;
        int [] a1 = new int[n*2]; //n*2 is double the size of array 5*2=10.
        for(int i=0;i<n;i++){
            a1[i]=arr[i];     // a1[i] this will store 0 to 4.
            a1[n+i]=arr[i];   // a1[n+i] this will store 5 to 9.
        }
        System.out.print(Arrays.toString(a1));
    }
}
