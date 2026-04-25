package lab.work.OOPS;

public class assi1_que4 {
    public static void main(String[] args) {
      student1 [] student = new student1[5];
      student1 s1 = new student1(11,"lalit" ,60,70,80);
      student [0] = s1;
      student [1] = new student1(12,"amit",62,70,86);
      student [2] = new student1(13,"mit",70,40,66);
      student [3] = new student1(14,"tapan",75,80,86);
      student [4] = new student1(15,"ankur",50,70,60);

      for (student1 s : student){
          System.out.println(s.getName()+" "+s.getTotalmarks());
      }
      student1 [] top3 = s1.gettop3(student);
        System.out.println("top3 : "+ top3[0].getName() +" , "+top3[1].getName()+" , "+top3[2].getName());
    }
}
class student1{
    int rollno ;
    String name ;
    int mark1;
    int mark2;
    int mark3;
    int totalmarks ;

    student1(int rollno , String name ,int mark1,int mark2,int mark3 ){
        this.rollno =   rollno ;
        this.name = name;
        this .mark1 =  mark1;
        this .mark2 = mark2;
        this .mark3 = mark3;
       this.totalmarks = mark1+mark2+mark3;
    }
    public String getName() {
        return name;
    }

    public void displaydetails(){
        System.out.println("roll no : "+ rollno);
        System.out.println("name : "+ name);
        System.out.println("totalmarks : "+ totalmarks);
    }


    public student1[] gettop3 (student1[] student){
        for (int i = 0; i <student.length ; i++) {
            for (int j = 0; j <student.length -1 -i ; j++) {
                if (student[j].totalmarks < student[j+1].totalmarks){
                    student1 temp = student[j];
                    student[j] = student[j+1];
                    student[j+1] = temp;
                }
            }
        }
      student1 [] top3 = new student1[3];
        top3[0] = student[0];
        top3[1] = student[1];
        top3[2] = student[2];
        return top3;
    }


    public int getTotalmarks() {
        return totalmarks;
    }
}