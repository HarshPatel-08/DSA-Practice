package Arrays;

public class Q27BinarySearch {
    public static void main(String[] args) {
        //Binary search
        // time = O(log n)
        //space = O(n)
        //Auxiliary space = O(1)
        int [] arr = {1,2,3,4,5,6,7,8,9,10,30,44};
        int k=30;
        int left=0;
        int right=arr.length-1;
        while(left<=right){
            int midIdx =(left+right)/2;
            if(arr[midIdx]==k){
                System.out.print("Present");
                return;
            }
            else if(arr[midIdx]>k){
                right=midIdx-1;
            }
            else {
                left=midIdx+1;
            }
        }
        System.out.print("Not present");
    }
}
