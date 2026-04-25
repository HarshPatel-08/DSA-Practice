package Hashset_HashMap;

import java.util.HashSet;
import java.util.Objects;

public class Question11 {
    static void main() {
        HashSet<student> hash = new HashSet<>();
        hash.add(new student(1,"abc"));
        hash.add(new student(1,"abc"));
        hash.add(new student(1,"abc"));
        hash.add(new student(1,"abc"));

        System.out.println(hash.size());
    }

}
class student {
    int rNo;
    String Name;

    student(int rNo,String Name) {
        this.rNo = rNo;
        this.Name=Name;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        student student = (student) o;
        return rNo == student.rNo && Objects.equals(Name, student.Name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(rNo, Name);
    }
}
