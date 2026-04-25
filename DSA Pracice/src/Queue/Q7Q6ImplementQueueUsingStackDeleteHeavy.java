package Queue;

import java.util.Stack;

public class Q7Q6ImplementQueueUsingStackDeleteHeavy {
    static void main() {
        enqueue(10);
        enqueue(20);
        enqueue(30);
        peek();
        System.out.println(dequeue());
        peek();

    }
    static Stack<Integer> stack1=new Stack<>();
    static Stack<Integer> stack2=new Stack<>();

    static void enqueue(int value){

        stack1.push(value);

    }
    static int dequeue(){
        if(stack1.isEmpty()){
            return -1;
        }
        while(!stack1.isEmpty()){
            stack2.push(stack1.pop());
        }
        int val=stack2.pop();
        while(!stack2.isEmpty()){
            stack1.push(stack2.pop());
        }
        return val;
    }
    static void peek(){
        if(stack1.isEmpty()){
            System.out.println("Queue is empty");
            return;
        }
        while(!stack1.isEmpty()){
            stack2.push(stack1.pop());
        }
        int val=stack2.peek();
        while(!stack2.isEmpty()){
            stack1.push(stack2.pop());
        }
        System.out.println(val);
    }
}
