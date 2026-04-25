package Arrays.Array;

import java.util.Arrays;

public class Q21DivideArrayIntoTwoArray {
    public static void main(String[] args) {
        //21. Given an array of even length - divide into two arrays
        int [] arr ={10,20,30,40,50,60};
        int n = arr.length;
        int [] a2= new int[n/2];
        int [] a3= new int[n/2];
        int n1=arr.length/2;
        for(int i=0;i<n1;i++){
            a2[i]= arr[i];
            a3[i]=arr[n1+i];
        }
        System.out.println("a2 = "+Arrays.toString(a2));
        System.out.println("a3 = "+Arrays.toString(a3));
    }
}
