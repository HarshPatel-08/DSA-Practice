package Recursion;

public class Question5 {
    static void main() {
        int [] arr ={10,20,30,40,50};
        fun(arr,0);
    }
    private static void fun(int [] arr,int  index){
        if(arr.length==index){
            return;
        }
        fun(arr,index+1);
        System.out.print(arr[index]+" ");
    }
}
