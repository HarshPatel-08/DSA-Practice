package Arrays.Array;

public class Q22CheckNumberIsDuplicate {
    public static void main(String[] args) {
        //Check if given number is duplicate or not
        int [] arr = {1,2,3,1,3,5,6,8,3};
        int x = 3;
            int count=0;
            for(int j=0;j<arr.length;j++){
                if(x==arr[j]){
                    count++;
                    if(count==2){
                        System.out.print("Duplicate");
                        return;
                    }
                }
            }
        System.out.print("Not duplicate");
    }
}
