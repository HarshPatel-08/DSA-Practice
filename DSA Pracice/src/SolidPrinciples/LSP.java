package SolidPrinciples;

public class LSP {

    //Loiskov Substitution Principle (LSP) states that objects of a superclass should be replaceable with objects of a subclass without affecting the correctness of the program. In other words, if class B is a subclass of class A, then we should be able to replace A with B without breaking the functionality of the program.
    public static void main(String[] args) {

    }
}
interface Bird {
    void eat();
}

interface FlyableBird extends Bird {
    void fly();
}
class Eagle implements FlyableBird {

    @Override
    public void fly() {
        System.out.println("Eagle is flying");
    }

    @Override
    public void eat() {
        System.out.println("Eagle is eating");
    }
}
class Ostrich implements Bird{
    @Override
    public void eat() {
        System.out.println("Ostrich is eating");
    }

}
class BirdHandler {
    public void handleBird(Bird bird) {
        bird.eat();
    }
    public void handleFlyingBird(FlyableBird bird) {
        bird.fly();
        bird.eat();
    }

}