package MultiThread.synchroniz;

public class counter {

    private int count=0;

    public synchronized void increment(){
//        synchronized (this){ //synchronized block
//            count++;
//        }
        count++;
    }
    public int getCount(){
        return count;
    }
}
