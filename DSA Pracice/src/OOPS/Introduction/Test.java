package OOPS.Introduction;

public class Test {

    public static void main(String[] args) {
        Dog dog1=new Dog("dollar","german",6);
        dog1.run();
    }
}
//create a class
class Dog{
    // states (properties,fields)
    String name;
    String breed;
    int age;

    public Dog(String name,String breed,int age){
        this.name=name;
        this.breed=breed;
        this.age=age;
    }
    //Behavior (method)
    public void bark(){
        System.out.println("woof woof!");
    }
    //behavior (method)
    public void run(){
        System.out.println(name+"  running");
    }
}