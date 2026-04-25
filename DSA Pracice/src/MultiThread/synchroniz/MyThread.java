package MultiThread.synchroniz;

public class MyThread extends Thread{

    private counter counter;

    public MyThread(counter counter) {
        this.counter=counter;
    }

    @Override
    public void run() {
        for (int i=1;i<=10000;i++){
            counter.increment();
        }
    }
}
