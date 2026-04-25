package Arrays.Array;

import java.util.Arrays;

public class Q29AllZeroFirst {
    public static void main(String[] args) {
        //put all zero first and after all one from array in same array.
        // time = O(n)
        //space = O(n)
        //Auxiliary space = O(1)
       int [] arr = {1,0,1,1,0,0,0,0,1,0};
        int left=0;
        int right=arr.length-1;
        while(left<right){
            if(arr[left]==1 && arr[right]==0){
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                right--;
                left++;
            }
            else if(arr[left]!=1){
                left++;
            }
            else{
                right--;
            }
        }
        System.out.print(Arrays.toString(arr));

        // Time = O(n)
        //space = O(n)
        //Auxiliary space = O(1)

//        int count =0;
//        for(int i=0;i<arr.length;i++){
//            if(arr[i]==0){
//                count++;
//            }
//        }
//        for(int i=0;i<count;i++){
//            arr[i]=0;
//        }
//        for(int i=count;i<arr.length;i++){
//            arr[i]=1;
//        }
//        System.out.print(Arrays.toString(arr));
    }
}
