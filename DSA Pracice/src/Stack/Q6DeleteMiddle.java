package Stack;

import java.util.Stack;

public class Q6DeleteMiddle {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        Stack<Integer> stack1 = new Stack<>();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);

        int mid=stack.size()/2;
        //we push half value in new stack.
        while(mid>0) {
            stack1.push(stack.pop());
            mid--;
        }
        //we reached middle element so we pop.
        stack.pop();
        // we push new stack element in original stack until its gets empty.
        while(!stack1.isEmpty()){
            stack.push(stack1.pop());
        }
        System.out.println(stack);
    }
}
