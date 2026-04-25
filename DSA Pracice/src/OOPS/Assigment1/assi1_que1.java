package lab.work.OOPS;

public class assi1_que1 {
    public static void main(String[] args) {
    student s1 = new student();
    s1.setStudDetails( 21,"amit",70,80,90);
//    s1.roll = 11;
//    s1.name = "amit";
//    s1.mark1=70;
//    s1.mark2 = 80;
//    s1.mark3 = 90;
    s1.displayStudDetails();
    }}
   class student{
        int roll ;
        String name ;
        int mark1;
        int mark2;
        int mark3;
        int totalmarks;
//        student(int roll ,String name ,int mark1,int mark2,int mark3){ // parameterized constructor
//            this.roll = roll;
//          this.name = name;
//          this.mark1 = mark1;
//            this.mark2 = mark2;
//            this.mark3 = mark3;
//        }
        public void  setStudDetails(int roll ,String name ,int mark1,int mark2,int mark3){
            this.roll = roll;
            this.name = name;
            this.mark1 = mark1;
            this.mark2 = mark2;
            this.mark3 = mark3;
        }
        public  int calculatetotal(){
            this.totalmarks  = mark1+mark2+mark3;
            return totalmarks;
        }

        public int getTotalmarks() {
                return totalmarks;
        }
        public  void  displayStudDetails(){
            System.out.println("roll no :"+ roll );
            System.out.println("name :"+ name );
            System.out.println("total marks  :"+  calculatetotal());

        }


}