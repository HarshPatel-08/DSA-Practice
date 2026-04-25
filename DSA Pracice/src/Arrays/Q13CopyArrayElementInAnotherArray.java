package Arrays;

import java.util.Arrays;

public class Q13CopyArrayElementInAnotherArray {
    public static void main(String[] args) {
//        Copy array element in another array
        int [] arr = {11,21,32,33,10};
        int n = arr.length;
        int [] a = new int [n];
        for(int i=0; i<n;i++){
            a[i]=arr[i];
        }
        System.out.println("a -"+ Arrays.toString(a));

    }
}
