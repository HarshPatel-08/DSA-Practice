package Arrays.Array;

public class Q25PrintUnique {
    //25. Print all unique numbers from array
    public static void main(String[] args) {
        int [] arr = {5,18,5,0,17,8,5,0};
        for(int j=0;j<arr.length;j++) {
            int count=0;
            for (int i = 0; i < arr.length; i++) {
                if (arr[j]==arr[i]) {
                    count++;
                    if (count == 2) {
                        break;
                    }
                }
            }
            if(count==1){
                System.out.print(arr[j]+" ");
            }
        }
    }
}
