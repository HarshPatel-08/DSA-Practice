package lab.work.OOPS;

public class assi1_que3 {
    public static void main(String[] args) {
    Account1 a1 = new Account1(511,"atul",5000);
    a1.withdraw(500);
    a1.deposit(1500);
    a1.displayaccountdetails();
    }
}
 class Account1{
    int accno;
    String name;
    double balance ;
    Account1(int accno , String name , double balance){
        this.accno = accno;
        this.name = name;
        this .balance = balance;
    }
    public double withdraw(int amout){
        balance = balance - amout;
        return balance;
    }
    public double deposit(int amount){
        balance = balance +amount;
        return balance;
    }
    public void setAccountDetails(int accno ,String name  ,double balance){
        this.accno = accno;
        this.name = name;
        this.balance = balance;
    }
    public void displayaccountdetails(){
        System.out.println(" account no : "+accno);
        System.out.println("acc holder name : "+ name);
        System.out.println("account balance : "+ balance);
    }

}