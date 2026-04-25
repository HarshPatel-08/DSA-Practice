package Queue;

public class Q1ImplementOfQueue {
    static void main() {
        int [] Queue=new int[5];
        int front=0;
        int rare=-1;

        rare=enqueue(Queue,rare,10);
        rare=enqueue(Queue,rare,20);
        front=dequeue(Queue,front,rare);
        front=dequeue(Queue,front,rare);

    }
    private static int enqueue(int [] arr , int rare,int value){
        if(rare==arr.length-1){
            System.out.println("Queue is full");
            return rare;
        }
        rare++;
        arr[rare]=value;
        return rare;
    }
    private static int dequeue(int [] arr,int front,int rare ){
        if(front>rare){
            System.out.println("Queue is empty");
            return front;
        }
        System.out.println(arr[front]);
        front++;
        return front;
    }
}
