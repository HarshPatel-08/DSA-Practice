

public class practice implements Runnable {

    @Override
    public void run() {
        System.out.println("Hello from thread!"+ Thread.currentThread().getState());
    }


    public static void main(String[] args) {

//        Thread t = new Thread(new practice());
//        t.start();

        Thread t2 = new Thread(()-> System.out.println("Hello from lambda thread!"+ Thread.currentThread().getState()));
        t2.start();
    }
}

