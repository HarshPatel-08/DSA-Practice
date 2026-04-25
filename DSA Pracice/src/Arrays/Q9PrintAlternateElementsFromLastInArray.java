package Arrays;

public class Q9PrintAlternateElementsFromLastInArray
{
    public static void main(String[] args) {
        //Print alternate elements from last in array
        // simple logic
        int [] a  ={-3,-1,-12,-40};
        int n = a.length;
        int max = a[0];   //max will store array 0 index value.
        for(int i = 0; i < n-1; i++){
            if (a[i] > max){
                max=a[i];
            }
        }
        System.out.println(max);
        int [] arr = {-1,-2,-34,-44};
        int l = arr.length;
        int largest = Integer.MIN_VALUE;  // In this largest store smallest integer value.
        for(int j=0;j<=l-1;j++){
            if(arr[j] > largest){
                largest=arr[j];
            }
        }
        System.out.println(largest);
    }
}
