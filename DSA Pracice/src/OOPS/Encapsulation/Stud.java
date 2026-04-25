package OOPS.Encapsulation;

public class Stud {

    public static void main(String[] args) {
        Student s1= new Student();
        s1.setMarks(-100);
        System.out.println(s1.getMarks());
    }
}
class Student{
    private int marks;

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        if (marks < 0) {
            System.out.println("We can't set marks negative!");
        } else {
            this.marks = marks;
        }
    }
}
