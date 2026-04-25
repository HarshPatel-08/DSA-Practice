package TryCatch;

public class FinallyBlock {
    static void main() {
        int [] arr= new int[3];

        System.out.println("hello");
        try{
            System.out.println(arr[5]);
        }catch (Exception e){
            System.out.println("Handling exception");
        }finally {
            System.out.println("i will run always");
        }
    }
}
