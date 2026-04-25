package Matrix;

public class Q20FullSorted {

    public static void main(String[] args) {
        int[][] arr = {{1, 4, 7},
                {8, 10, 11},
                {15, 18, 20}};

        int maxRow=-1;
        int row=arr.length;
        int col=arr[0].length;
        int TopRow=0,bottomRow=arr.length-1;
        int target=5;
        while(TopRow<=bottomRow){
            int mid=TopRow+(bottomRow-TopRow)/2;

            if(arr[mid][0]<=target &&
            arr[mid][col-1]>=target){
                maxRow=mid;
                break;
            }else if(target>arr[mid][0]){
                TopRow=mid+1;
            }else {
                bottomRow=mid-1;
            }
        }
        if(maxRow==-1){
            System.out.println("Value Not Found");
            return;
        }
        int left=0;
        int right=col-1;
        while(left<=right){
            int mid=left+(right-left)/2;
            if(arr[maxRow][mid]==target){
                System.out.println("Present");
                return;
            }else if(target>arr[maxRow][mid]){
                left=mid+1;
            }else{
                right=mid-1;
            }
        }
        System.out.println("Not Found");
    }
}
