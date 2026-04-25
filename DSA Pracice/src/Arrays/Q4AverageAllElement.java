package Arrays;

public class Q4AverageAllElement {
    public static void main(String[] args) {
        //Find average of all the element of array
        int [] arr = {10,19,17,10,8};
        int n = arr.length;
        float sum = 0;
        for(int i=0;i<=n-1;i++){
            sum+=arr[i];
        }
        System.out.print(sum/n);
    }
}
