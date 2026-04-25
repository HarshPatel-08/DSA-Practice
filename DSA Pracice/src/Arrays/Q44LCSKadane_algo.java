package Arrays.Array;

public class Q44LCSKadane_algo {
    public static void main(String[] args) {
        int [] arr={5,-2,-4,3,4,-2,3,-8};
        int n=arr.length-1;
        int max=Integer.MIN_VALUE;
        int currMax =0;
        for(int i=0;i<n;i++){
            currMax +=arr[i];
            if(currMax >max){
                max= currMax;
            }
            if(currMax <0){
                currMax =0;
            }
        }
        System.out.print(max);
    }
}
