package Recursion2;

public class Question4 {
    static void main() {
        int [] arr={1,2,3,4,5,6,7,8,9};
        int target=15;
        int right=arr.length-1;
        System.out.print(BinarySearch(arr,target,0,right));
    }
    private static boolean BinarySearch(int [] arr,int target,int left,int right){
     if(left<=right){
         return true;
     }
     int total=left-(right+left)/2;
     if(arr[total]==target){
         return true;
     }else if(arr[total]<target){
         return BinarySearch(arr,target,total+1,right);
     }else {
         return BinarySearch(arr,target,left, total-1);
     }
    }
}
