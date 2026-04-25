
package Arrays;

import java.util.Arrays;

public class Q18HowManyNumberSmallerThenInArray {
    public static void main(String[] args) {
        //18. How Many Numbers Are Smaller Than the Current Number - store in countArray
        int [] arr = {6,0,9,5,2,8};
        int n=arr.length;
        int [] a1 = new int[n];
        for(int i=0;i<n;i++){
            int count=0;
            for(int j=0;j<n;j++){
                if(arr[j]<arr[i]){
                    count++;
                }
            }
            a1[i]=count;
        }
        System.out.println(Arrays.toString(a1));
    }
}
