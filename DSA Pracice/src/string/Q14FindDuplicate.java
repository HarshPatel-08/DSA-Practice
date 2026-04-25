package string;

public class Q14FindDuplicate {
    public static void main(String[] args) {
        String s="Hello i am learning dsa H";
        s=s.toLowerCase();
        int [] arr=new int[128];
        for(int i=0;i<s.length();i++){
            char curLetter= s.charAt(i);
            arr[curLetter]=arr[curLetter]+1;
        }
        for(int i=0;i<128;i++){
            if(arr[i]>1&& arr[i]!=' '){
                System.out.print((char) i+" ");
            }
        }
    }
}
