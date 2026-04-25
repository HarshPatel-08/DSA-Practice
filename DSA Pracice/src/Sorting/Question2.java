package Sorting;

import java.util.ArrayList;
import java.util.Collections;

public class Question2{

    public static void main(String[] args) {
        ArrayList<Student> arr= new ArrayList<>();
        arr.add(new Student(3,"Harsh",90));
        arr.add(new Student(9,"Alish",92));
        arr.add(new Student(2,"Tejash",70));
        arr.add(new Student(8,"Nishal",50));
        arr.add(new Student(5,"Kurnal",80));
        Collections.sort(arr);
        System.out.println(arr);

    }
}
class Student implements Comparable<Student>{
    int rNo;
    String Name;
    int TotalMarks;

    public Student(int rNo, String name, int totalMarks) {
        this.rNo = rNo;
        Name = name;
        TotalMarks = totalMarks;
    }

    @Override
    public int compareTo(Student o) {
        return this.rNo-o.rNo;

    }

    @Override
    public String toString() {
        return"{" +"rNo="+rNo+" Name=" + Name+" Marks=" + TotalMarks+"}";
    }
}
