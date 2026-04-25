package LeetcodePatterns.SlidingWindow;

public class Question1 {

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 3, 4, 5, 1};
        //Brute force o(n2)
//        int k = 4;
//        int l = 0;
//        int r = k - 1;
//        int max = Integer.MIN_VALUE;
//        while(r<arr.length-1){
//            int sum=0;
//            for(int i=l;i<=r;i++){
//                sum+=arr[i];
//            }
//            l++;
//            r++;
//            max=Math.max(sum,max);
//        }
//        System.out.println(max);
        // Better Approach o(n*n)
//        int l=0;
//        int r=0;
//        int sum=0;
//        int k=14;
//        int max=Integer.MIN_VALUE;
//        while(r<=arr.length-1){
//            sum+=arr[r];
//            while(sum>k){
//                sum-=arr[l];
//                l++;
//            }
//            if(sum<=k){
//                max=Math.max(max,r-l+1);
//            }
//            r++;
//        }
//        System.out.println(max);
        //optimal approach
        int l=0;
        int r=0;
        int sum=0;
        int k=14;
        int max=Integer.MIN_VALUE;
        while(r<=arr.length-1){
            sum+=arr[r];
            if(sum>k){
                sum-=arr[l];
                l++;
            }
            if(sum<=k){
                max=Math.max(max,r-l+1);
            }
            r++;
        }
        System.out.println(max);
    }
}
