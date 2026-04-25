package Arrays;

import java.util.Arrays;

public class Q34_rotated_array {
    public static void main(String[] args) {
        int [] arr={1,2,3,4,5};
        int n=arr.length;
        int d=103%n;
        for(int i=1;i<=d;i++){
            int temp=arr[0];
            int end=n-1;
            int j=1;
            while(j<n){
                arr[j-1]=arr[j];
                j++;
            }
            arr[end]=temp;
        }
        System.out.print(Arrays.toString(arr));
    }
}
