package Arrays;

import java.util.Arrays;

public class Q17ReverseArrayInMemory {
//    Reverse an array in memory
public static void main(String[] args) {
    int [] a = {1,2,3,4,5};
    int n = a.length;
    for(int i=0;i<n/2;i++){
        int temp =a[i];
        a[i]=a[n-1-i];
        a[n-1-i] = temp;
    }
    System.out.println(Arrays.toString(a));
}
}
