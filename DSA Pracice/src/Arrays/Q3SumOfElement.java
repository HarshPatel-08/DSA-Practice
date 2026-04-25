package Arrays;

public class Q3SumOfElement {
    public static void main(String[] args) {
        //Sum of array element
        int [] arr ={10,15,25,11};
        int sum = 0;
        int n = arr.length;
        for(int i = 0;i<=n-1;i++){
            sum += arr[i];
        }
        System.out.print(sum);
        }
}
