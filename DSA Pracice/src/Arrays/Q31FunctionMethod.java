package Arrays;

public class Q31FunctionMethod {
    public static void main(String[] first) {
    int [] arr = new int[5];
    int p=0;
    System.out.println(isEmpty(p));
    p=insert(10,arr,p);
    p=insert(10,arr,p);
    p=insert(30,arr,p);
    System.out.println(find(arr,40,p));
    p=insert(40,arr,p);
    p=insert(50,arr,p);
    update(arr,p,30,33);
    p=delete(arr,p,10);
    System.out.println(size(p));
    print(arr,p);

}
    public static int delete(int[]arr,int p,int value){
        for(int j=0;j<p;j++){
            if(arr[j]==value) {
                for (int i = j; i < p-1; i++) {
                    arr[i] = arr[i + 1];
                }
                p--;
                j--;
            }
        }
        return p;
    }
    public static boolean isEmpty(int p){
        return p==0;
    }
    public static int size(int p){
        return p;
    }
    public static boolean find(int []arr,int value,int p){
        for(int i=0;i<p;i++){
            if(arr[i]==value){
                return true;
            }
        }
        return false;
    }
    public static void update(int []arr,int p,int old,int newV){
        for(int i=0;i<p;i++){
            if(arr[i]==old){
                arr[i]=newV;
            }
        }
    }
    public static void print(int []arr,int p){
        for(int i=0;i<p;i++) {
            System.out.print(arr[i]+" ");
        }
    }
    public static int insert(int value,int []arr,int p){
        if(p==arr.length){
            System.out.print("full");
            return p;
        }
        arr[p]=value;
        p++;
        return p;
    }
}
