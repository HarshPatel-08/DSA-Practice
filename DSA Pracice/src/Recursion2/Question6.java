package Recursion2;



public class Question6 {
    static void main() {
        String str="abc";
        char[] arr=str.toCharArray();
        permutation(arr,0,arr.length-1);

    }
    private static void permutation(char [] arr,int l,int r){
        if(l==r){
            System.out.println(String.valueOf(arr));
        }
        for(int i=l;i<=r;i++){
            swap(arr,l,i);
            permutation(arr,l+1,r);
            swap(arr,l,i);
        }

    }
    private static void swap(char [] arr,int l,int r){
        char ch=arr[l];
        arr[l]=arr[r];
        arr[r]=ch;
    }
}
