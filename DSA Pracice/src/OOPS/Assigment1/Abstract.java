package OOPS.Assigment1;

public class Abstract {
    public static void main(String[] args) {
        dog d1=new dog();
        d1.sound();
    }
}
abstract class Animal {
    String Name;
    int Legs;


    abstract public void sound();

    void Eat(){
        System.out.println("food");
    }
}
class dog extends Animal{
    public void sound(){
        System.out.println("Bark");
    }
}
