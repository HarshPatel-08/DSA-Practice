package lab.work.OOPS;

public class assi1_que2 {
    public static void main(String[] args) {
        account a1 = new account(50001, "ajat", 5151, 7.5);
        a1.calculateInterest(1);
        a1.Displaydetails();
    }
}
   class account {
        int accno ;
        String name ;
        double balance ;
        double interestrate;
        account(int accno,String name,double balance,double interestrate){
            this.accno = accno;
            this.name = name;
            this .balance = balance;
            this.interestrate = interestrate;
        }
        public double calculateInterest(int time  ){
           balance = balance+ ((balance*interestrate*time)/100);
            return balance;
        }
        public void Displaydetails(){
            System.out.println("account no : " + accno );
            System.out.println("acc holder name : " + name );
            System.out.println("Interest rate : " + interestrate);
            System.out.println("total balance : " + balance );

        }
    }