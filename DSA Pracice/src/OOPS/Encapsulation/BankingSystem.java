package OOPS.Encapsulation;

public class BankingSystem {

    public static void main(String[] args) {
        BankAccount b1 = new BankAccount(1000);
        b1.deposit(1000);
        System.out.println(b1.getBalance());
        b1.Withdraw(50);
        System.out.println(b1.getBalance());

    }
}
class BankAccount{
    private double balance;

    public BankAccount(double balance) {
        if(balance>0){
            this.balance = balance;
        }else{
            System.out.println("Initial balance cannot be in negative !");
            this.balance=0;
        }
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double Amount){
        if(Amount<0){
            System.out.println("Amount must be in positive !");
            return;
        }else {
            balance += Amount;
            System.out.println("Deposit : " + Amount);
        }
    }

    public void Withdraw(double Amount){
        if(Amount<0 && balance<Amount){
            System.out.println("Invalid withdraw amount !");
        }else{
            balance-=Amount;
            System.out.println("Withdraw: "+ Amount);
        }
    }
}
