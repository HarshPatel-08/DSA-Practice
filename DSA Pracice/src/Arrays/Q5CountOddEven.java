package Arrays;

public class Q5CountOddEven {
    public static void main(String[] args) {
        //Count odd / even element in array
        int [] arr = {2,21,22,41,31,49};
        int even = 0;
        int odd = 0;
        int n = arr.length;
        for(int i=0;i<=n-1;i++){
            if(arr[i]%2==0){
                even++;
            }
            else{
                odd++;
            }
        }
        System.out.print("Even:"+even+" "+"Odd:"+odd);
    }
}
