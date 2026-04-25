package LeetcodePatterns.SlidingWindow;

public class Question2 {

    public static void main(String[] args) {
        int [] arr={1,1,1,0,0,0,1,1,1,1,0};
        int l=0;
        int r=0;
        int n=arr.length;
        int max=0;
        int zero=0;
        int k=2;

//        T.C:- o(n)

//        while(r<n){
//            if(arr[r]==0){
//                zero++;
//            }
//            if(zero>k){
//                if(arr[l]==0){
//                    zero--;
//                }
//                l++;
//            }
//            if(zero<=k){
//                max=Math.max(max,r-l+1);
//            }
//            r++;
//        }
//        System.out.println(max);

        //T.C:- o(n2)

//        for(int i=0;i<n;i++){
//            int c=0;
//            for(int j=i;j<n;j++){
//                if(arr[j]==0){
//                    c++;
//                }
//                if(c<=k){
//                    max=Math.max(max,j-i+1);
//                }else{
//                    break;
//                }
//            }
//        }

//        T.C:- o(n+n)

//        while(r<n){
//            int c=0;
//            while(c>k){
//                if(arr[l]==0){
//                    c--;
//                }
//                l++;
//            }
//            if(c<=k){
//                max=Math.max(max,r-l+1);
//            }
//            r++;
//        }
//
    }
}
