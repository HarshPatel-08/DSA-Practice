package TryCatch;

import java.util.Scanner;

public class CustomException {
    static void main() {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter Age");
        try {
            int age = sc.nextInt();
            if (age > 100) {
                throw new ArithmeticException("You do not pass age more then 100");
            }
        }catch (Exception e){
            System.out.println(e);
        }
    }
}
class MyException extends Exception{

    public MyException(String message){
        super(message);
    }
}