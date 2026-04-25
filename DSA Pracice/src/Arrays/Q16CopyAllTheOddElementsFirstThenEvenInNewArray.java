package Arrays;

import java.util.Arrays;

public class Q16CopyAllTheOddElementsFirstThenEvenInNewArray {
    public static void main(String[] args) {
//        Copy all the odd elements first then even in new array
        int [] a1 = {1,2,5,4,9};
        int n=a1.length;
        int [] a2 = new int[n];
        int j=0;
        for(int i=0;i<n;i++){
            if(a1[i]%2!=0){
                a2[j] = a1[i];
                j++;
            }
        }
        for(int i=0;i<n;i++){
            if(a1[i]%2==0){
                a2[j]=a1[i];
                j++;
            }
        }
        System.out.println(Arrays.toString(a2));
    }
}
