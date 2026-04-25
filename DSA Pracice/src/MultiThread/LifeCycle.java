package MultiThread;

public class LifeCycle extends Thread{
    @Override
    public void run() {
        System.out.println("RUNNING");
        try{
            Thread.sleep(2000);  // here we stop the lc thread
        }catch (InterruptedException e){
            System.out.println(e);
        }
    }

    static void main() throws InterruptedException{
        LifeCycle lc= new LifeCycle();
        System.out.println(lc.getState());  // A Thread is created but Not Start yet
        lc.start();
        System.out.println(lc.getState());  // A Thread is in a state it ready to run wait for cpu
        Thread.sleep(100); // we stop main thread to for seconde so cpu will executed run method
        System.out.println(lc.getState());// lc thread is stop so it will so waiting
       lc.join();// here we wait for lc to complete to all process
        System.out.println(lc.getState()); // if lc join then will terminate
    }
}
