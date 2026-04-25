package Arrays;

public class Q15PrintOddElementsFirstThenEvenElements {
    public static void main(String[] args) {
//         Print odd elements first then even elements from array
        int [] arr = {1,2,5,4,3,6};
        int n = arr.length;
        for(int i=0;i<n;i++){
            if(arr[i]%2!=0){
                System.out.print(arr[i]+" ");
            }
        }
        for(int i=0;i<n;i++){
            if(arr[i]%2==0){
                System.out.print(arr[i]+" ");
            }
        }
    }
}
