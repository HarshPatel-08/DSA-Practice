package Queue;

import java.util.Stack;

public class Q6ImplementQueueUsingStackInsertHeavy {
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
        while(!stack1.isEmpty()){
            stack2.push(stack1.pop());
        }
        stack1.push(value);
        while(!stack2.isEmpty()){
            stack1.push(stack2.pop());
        }
    }
    static int dequeue(){
        if(stack1.isEmpty()){
            return -1;
        }
        return stack1.pop();
    }
    static void peek(){
        if(stack1.isEmpty()){
            System.out.println("Queue is empty");
        }
        else{
            System.out.println(stack1.peek());
        }
    }
}
