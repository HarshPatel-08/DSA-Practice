package OOPS.Assigment1;

public class SuperKeyword {
    public static void main(String[] args) {
        student s1= new student(21,"harsh",1);
    }
}

class person{
    private int age;
    private String name;

    public person(int age, String name) {
        this.age = age;
        this.name = name;
    }
    public void printAny(){
        System.out.println("Inside Person");
    }
}

class student extends person{
    private int rNo;

    public student(int age, String name, int rNo) {
        super(age, name);
        this.rNo = rNo;
        super.printAny();
    }
    public void printAny (){
        System.out.println("Inside Student");
    }
}