package Arrays.Array;

import java.util.Arrays;

public class Q30EvenFirst {
    public static void main(String[] args) {
        //put all even first and after all odd.
        // time = O(n)
        //space = O(n)
        //Auxiliary space = O(1)
        int [] arr = {2,6,5,13,14,18,21};
        int left=0;
        int right=arr.length-1;
        while(left<right){
            if(arr[left]%2==0){
                left++;
            }
            else if(arr[right]%2==1){
                right--;
            }
            else{
                int temp = arr[left];
                arr[left]=arr[right];
                arr[right]=temp;
                left++;
                right--;
            }
        }
        System.out.print(Arrays.toString(arr));
    }
}
