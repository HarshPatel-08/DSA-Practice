package Arrays;

public class Q8PrintAlternateElementsFromArray {
    public static void main(String[] args) {
        //print alternate elements from array
        int [] arr = {1,22,12,23,33,22};
        int n = arr.length;
        for(int i=n-1;i>=0;i-=2){
            System.out.println(arr[i]);
        }
    }
}
