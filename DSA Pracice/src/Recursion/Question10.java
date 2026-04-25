package Recursion;

public class Question10 {
    static int max=Integer.MIN_VALUE;
    static void main() {
        int [] arr = {1,2,3,5,6,5};
        largest(arr,0);
        System.out.println(max);

    }
    private static void largest(int [] arr,int index){
        if(arr.length-1==index){
            return ;
        }
        if(arr[index]>max){
            max=arr[index];
        }
        largest(arr,index+1);
    }
}
