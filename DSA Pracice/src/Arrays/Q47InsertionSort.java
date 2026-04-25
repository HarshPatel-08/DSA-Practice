package Arrays;

import java.util.Arrays;

public class Q47InsertionSort {
    public static void main(String[] args) {
        int [] arr ={5,4,1,2,3};
         for(int i=1;i<arr.length;i++){
             int temp = arr[i];
             int j=i-1;
             while(j>=0 && arr[j]>temp){
                 arr[j+1]=arr[j];
                 j--;
             }
             arr[j+1]=temp;
         }
        System.out.print(Arrays.toString(arr));
    }
}
