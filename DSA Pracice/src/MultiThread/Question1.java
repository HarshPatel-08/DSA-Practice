package MultiThread;

public class Question1 {
    static void main() {
        multi m= new multi();
        for(int i=1;i<=100;i++) {
        Thread t1= new Thread(m);
            t1.start();
        }
    }
}

//Extends Thread

//class multiThread extends Thread {
//    @Override
//    public void run() {
//        System.out.println("hello " + getName() + " " + threadId());
//    }
//}
class multi implements Runnable{
    @Override
    public void run() {
        for (int i=1;i<=50;i++) {
            System.out.println("hello ");
        }
    }
}