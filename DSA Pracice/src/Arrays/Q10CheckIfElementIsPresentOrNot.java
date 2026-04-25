package Arrays;

public class Q10CheckIfElementIsPresentOrNot {
    public static void main(String[] args) {
        //Check if element is present or not
        int []arr = {1,2,44,45,51,33};
        int k = 2;
        int n = arr.length;
        for(int i =0;i<n;i++){
            if(k==arr[i]){ // If condition is true then print statement and stop the program.
                System.out.println("Present");
                return;
            }
        }
        System.out.println("Not Present");   //If condition is false it will print this.
    }
}
