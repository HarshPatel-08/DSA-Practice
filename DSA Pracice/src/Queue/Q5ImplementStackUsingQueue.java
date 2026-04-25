package Queue;

import java.util.LinkedList;
import java.util.Queue;

public class Q5ImplementStackUsingQueue {
    static void main() {

        push(10);
        push(20);
        push(30);
        peek();
        pop();
        peek();

    }

    static Queue<Integer>queue1=new LinkedList<>();
    static Queue<Integer>queue2=new LinkedList<>();

    static void push(int value){
        while(!queue1.isEmpty()){
            queue2.offer(queue1.poll());
        }
        queue1.offer(value);
        while(!queue2.isEmpty()){
            queue1.offer(queue2.poll());
        }
    }
    static void pop(){
        System.out.println(queue1.poll());
    }
    static void peek(){
        System.out.println(queue1.peek());
    }

}
