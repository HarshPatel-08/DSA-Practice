package Recursion2;

public class Question3 {
    static void main() {
        int [] arr={1,2,3,6,5};
        System.out.println(isSorted(arr,arr.length));
    }
    private static boolean isSorted(int[] arr,int n){
        if(n==1||n==0){
            return true;
        }
        return arr[n-1]>=arr[n-2] && isSorted(arr,n-1);
    }
}
