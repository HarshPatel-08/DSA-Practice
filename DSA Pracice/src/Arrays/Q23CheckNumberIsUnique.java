package Arrays.Array;

public class Q23CheckNumberIsUnique {
    public static void main(String[] args) {
        //23. Check if given number is unique or not
        int [] arr = {2,5,9,2,8,5,3,4,9};
        int k = 4;
        int count=0;
        for(int i=0;i<arr.length;i++){
            if(k==arr[i]){
                count++;
                if(count==2){
                    System.out.println("Not Unique");
                    return;
                }
            }
        }
        System.out.println("Unique");
    }
}
