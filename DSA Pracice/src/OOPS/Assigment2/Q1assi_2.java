package OOPS.Assigment2;


import java.util.Scanner;

public class Q1assi_2 {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.input();
        s1.show();
        System.out.println("Total Marks Obtain: "+s1.TotalMarks());
        System.out.println("Average Mark: "+s1.GetAverage());
        System.out.println("Highest Subject Mark: "+s1.GetHighest());
        System.out.println("Lowest Subject Mark: "+s1.GetLowest());
        System.out.println("Total Pass Subject : "+s1.GetPassCount());


        Student s2 =new Student();
        s2.input();
        s2.show();
        System.out.println("Total Marks Obtain: "+s2.TotalMarks());
        System.out.println("Average Mark: "+s2.GetAverage());
        System.out.println("Highest Subject Mark: "+s2.GetHighest());
        System.out.println("Lowest Subject Mark: "+s2.GetLowest());
        System.out.println("Total Pass Subject : "+s2.GetPassCount());

        System.out.println("Total Student: " + Student.TotalStudent());
    }
}


class Student {
    int RollNo;
    String Name;
    int TotalMarks;
    static int Number;
    int [] Marks;


    public Student() {
        Number++;
        this.RollNo = Number;
        this.Name = "";
        this.TotalMarks =0;
        this.Marks = new int [5];
    }


    public void input(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your Name: ");
        this.Name= sc.nextLine();

        System.out.println("Enter 5 subject Marks:");
        for(int i=0;i<Marks.length;i++){
            System.out.println("Subject " + (i+1)+" :");
            this.Marks[i]=sc.nextInt();
        }
    }

    public void show(){
        System.out.println("RollNo: "+ RollNo);
        System.out.println("Name: "+Name);
        for(int i=0;i<Marks.length;i++){
            System.out.println("Subject"+(i+1)+" : "+Marks[i]);
        }
    }
    public int TotalMarks(){
        for(int i=0;i<Marks.length;i++){
            TotalMarks+=Marks[i];
        }
        return TotalMarks;
    }
    public static int TotalStudent(){
        return Number;
    }

    public int GetHighest(){
        int Highest=Marks[0];
        for(int i=0;i<Marks.length;i++){
            if(Marks[i]>Highest){
                Highest=Marks[i];
            }
        }
        return Highest;
    }

    public int GetLowest(){
        int lowest=Marks[0];
        for(int i=0;i<Marks.length;i++){
            if(Marks[i]<lowest){
                lowest=Marks[i];
            }
        }
        return lowest;
    }

    public int GetAverage(){
        return TotalMarks/Marks.length;
    }
    public int GetPassCount(){
        int pass=0;
        for(int i=0;i<Marks.length;i++){
            if(Marks[i]>=50){
                pass++;
            }
        }
        return pass;
    }
}