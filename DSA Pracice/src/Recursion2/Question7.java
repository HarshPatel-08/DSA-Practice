package Recursion2;

public class Question7 {
    static void main() {
        int n=3;
        char [] arr = new char[n];
        GenerateBinaryString(arr,0,n);
    }
    private static void GenerateBinaryString(char[] arr,int i,int n){
        if(i==n){
            System.out.println(String.valueOf(arr));
            return;
        }

        arr[i]='0';
        GenerateBinaryString(arr,i+1,n);

        arr[i]='1';
        GenerateBinaryString(arr,i+1,n);
    }
}
