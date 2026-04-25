package Arrays.Array;

public class Q32sSecondLargest {
    public static void main(String[] args) {
        // second largest.
        int [] arr = {2,0,9,5,4,3};
        int max1=Integer.MIN_VALUE;
        int max2=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max1){
                max2=max1;
                max1=arr[i];
            }
            else if(arr[i]>max2 && max1!=arr[i]){
                max2=arr[i];
            }
        }
        System.out.print(max2);
    }
}
