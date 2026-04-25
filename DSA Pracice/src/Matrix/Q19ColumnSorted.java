package Matrix;

public class Q19ColumnSorted {

    public static void main(String[] args) {
        int[][] arr = {
                {1, 4, 7},
                {2, 5, 8},
                {3, 6, 9}
        };
        int row=arr.length;
        int col= arr[0].length;
        int target=6;
        for(int i=0;i<row;i++){
            int left=0;
            int right=col-1;
            while(left<=right){
                int mid=left+(right-left)/2;
                if(arr[i][mid]==target){
                    System.out.println("Present");
                    return;
                }else if(target>arr[i][mid]){
                    left=mid+1;
                }else{
                    right=mid-1;
                }
            }
        }
        System.out.println("Not present");
    }
}
