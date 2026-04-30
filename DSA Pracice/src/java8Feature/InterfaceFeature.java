package java8Feature;

public class InterfaceFeature {

    public static void main(String[] args) {

        dog d = new dog();
        d.eat();
        d.sleep();
        Animal.run();
    }
}

interface Animal {
    void eat();                              // abstract method
    default void sleep() {                   // default method
        System.out.println("Animal is sleeping");
    }
    static void run() {                       // static method
        System.out.println("Animal is running");
    }

}
class dog implements Animal {
    @Override
    public void eat() {
        System.out.println("Dog is eating");
    }
    // no need to override sleep() method because it is a default method in the interface


}
