package OOPS.Assigment1;

import java.util.Scanner;

public class PolymorphismRunTime {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter choice (1 or else)");
        int choice = sc.nextInt();
        bank bank=null;
        if(choice ==1){
            bank=new sbi();
        }else{
            bank=new kotak();
        }
        bank.rate();
    }
}
class bank{

    public void rate(){
        System.out.println(4);
    }
}
class sbi extends bank{

}
class kotak extends bank{
    public void rate(){
        System.out.println(5);
    }
}
