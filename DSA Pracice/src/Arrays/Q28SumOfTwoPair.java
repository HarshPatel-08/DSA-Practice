package Arrays.Array;

public class Q28SumOfTwoPair {
    public static void main(String[] args) {
        //Sum of two pair.
        // time = O(n^2)
        //space = O(n)
//        //Auxiliary space = O(1)
        int [] arr = {1,3,2,4,5,6};
        int k=10;
//        for(int i=0;i<arr.length-1;i++){
//            for(int j=1;j<arr.length;j++){
//                if((arr[i]+arr[j])==k){
//                    System.out.print("Present");
//                    return;
//                }
//            }
//        }
//        System.out.print("Not Present");
        // time = O(n)
        //space = O(n)
        //Auxiliary space = O(1)

//        int left=0;
//        int right=arr.length-1;
//        while(left<right){
//            int sum=arr[left]+arr[right];
//            if(sum==k){
//                System.out.print("Present");
//                return;
//            }
//            else if(sum>k){
//                right--;
//            }
//            else{
//                left++;
//            }
//        }
//        System.out.print("Not Present");

        // time = O(n log n)
        //space = O(n)
        //Auxiliary space = O(1)

        for(int i=0;i<arr.length-1;i++){
            int diff=k-arr[i];
            int left=0;
            int right=arr.length-1;
            while(left<right){
                int midIdx=(left+right)/2;
                if(arr[midIdx]==diff){
                    System.out.print("Present");
                    return;
                }
                else if(arr[midIdx]>diff){
                    right=midIdx-1;
                }
                else{
                    left=midIdx+1;
                }
            }
        }
    }
}



