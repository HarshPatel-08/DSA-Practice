package Sorting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Question3 {

    public static void main(String[] args) {
        ArrayList<Student1> arr= new ArrayList<>();
        arr.add(new Student1(3,"Harsh",90));
        arr.add(new Student1(9,"Alish",92));
        arr.add(new Student1(2,"Tejash",70));
        arr.add(new Student1(8,"Nishal",50));
        arr.add(new Student1(5,"Kurnal",80));
        Comparator<Student1> byName= ((o1,o2)->o1.Name.compareTo(o2.Name));
       Comparator<Student1> byrNo=((o1, o2) -> Integer.compare(o1.rNo, o2.rNo));
       Comparator<Student1> byMarks=((o1, o2) -> Integer.compare(o1.TotalMarks, o2.TotalMarks));

        arr.sort(byName);
        System.out.println(arr);
    }
}
class Student1{
    int rNo;
    String Name;
    int TotalMarks;


    public Student1(int rNo, String name, int totalMarks) {
        this.rNo = rNo;
        Name = name;
        TotalMarks = totalMarks;
    }

    @Override
    public String toString() {
        return "{ "+rNo+" "+Name+" "+TotalMarks+" }";
    }
}
