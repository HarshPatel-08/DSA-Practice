package Arrays;

import java.util.Arrays;

public class Q45BubbleSort {
    public static void main(String[] args) {
        //bubble sort
        int [] arr={4,5,3,2,1,7,6};
        for(int i=0;i<arr.length-1;i++){
            for(int j=0;j<arr.length-i-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        System.out.print(Arrays.toString(arr));
    }
}
