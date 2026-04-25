package Arrays;

public class Q2ArrayInReverse {
    public static void main(String[] args) {
       // Print array in reverse order
        int [] arr ={11,12,21,32,11};
        int n = arr.length;
        for(int i = n - 1; i>=0;i--){
            System.out.print(arr[i] + " ");
        }
    }
}
