package Arrays;

public class Q24CommonBetweenTwoArray {
    public static void main(String[] args) {
        //24. Find common elements between two arrays (first array unique element)
        int [] a1 = {2,5,6,0,8,13,20};
        int [] a2 = {5,8,5,0,17,8,5};
        int n1=a1.length;
        int n2=a2.length;
        for(int i=0;i<n1;i++){
            for(int j=0;j<n2;j++){
                if(a1[i]==a2[j]){
                    System.out.println(a1[i]);
                    break;
                }
            }
        }
    }
}
