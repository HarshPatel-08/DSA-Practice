package TryCatch;

public class Question1 {
    static void main() {
//        Integer ab= Integer.valueOf("10");
//        System.out.println(ab*2);
//        Integer a= 15; //Autoboxing
//
//        int c=ab;   //Unboxing
//        System.out.println(c);

        int [] ar=new int[3];
//        String str="el";
//        try {
//            System.out.println(str.charAt(3));
//            System.out.println(ar[4]);
//        }catch (StringIndexOutOfBoundsException e){
//            System.out.print(e.getMessage());
//        }
        try {
            print(ar);
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
    static int print(int [] a) throws ArithmeticException{
        return a[8];
    }
}

