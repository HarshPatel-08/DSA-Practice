package Recursion;

public class Question4{
    static void main() {
        int [] arr ={1,2,3,4,5};
        fun(arr,0);
    }
    private static void fun(int [] arr , int index){
        if(index==arr.length){
            return;
        }
        System.out.print(arr[index]);
        fun(arr,index+1);
    }
}
