import java.util.ArrayList;

public class Practice2  {

    public static void main(String[] args) {
        int [] arr ={1,2,1};

        subset(arr,0,new ArrayList<>(),0,2);
    }
    public static void subset(int[] arr, int i,ArrayList<Integer>list,int sum,int target) {
        if(arr.length==i){

            if(sum==target){
                System.out.println(list.toString());
            }
            return;
        }
        sum+=arr[i];
        list.add(arr[i]);
        subset(arr,i+1,list,sum,target);
        sum-=arr[i];
        list.remove(list.size()-1);
        subset(arr,i+1,list,sum,target);
    }
}
