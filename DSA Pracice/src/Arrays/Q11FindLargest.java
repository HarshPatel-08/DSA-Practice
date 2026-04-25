package Arrays;

public class Q11FindLargest {
    public static void main(String[] args) {
//        Find largest (maximum) element from array
        int [] arr = {-1,23,32,11,23};
        int n = arr.length;
        int max = arr[0];
        for(int i=0; i<n;i++){
            if(arr[i]>max){
                max = arr[i];
            }
        }
        System.out.print(max);
    }
}
