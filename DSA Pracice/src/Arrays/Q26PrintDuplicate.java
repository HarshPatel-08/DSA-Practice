package Arrays;

public class Q26PrintDuplicate {
    //26. Print all duplicate numbers from array
    public static void main(String[] args) {
        int [] arr = {2,5,0,2,6,99,0,0,6};
        int czero=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==0){
                czero++;
                if(czero==2){
                    System.out.print(0+" ");
                }
            }
        }
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]==0){
                continue;
            }
            int count=0;
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    count++;
                    arr[j]=0;
                }
            }
            if(count>0){
                System.out.print(arr[i]+" ");
            }
        }
    }
}
