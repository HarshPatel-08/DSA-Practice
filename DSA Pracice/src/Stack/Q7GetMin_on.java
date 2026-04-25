package Stack;

import java.util.Stack;

public class   Q7GetMin_on {
    public static void main(String[] args) {
        push(10);
        push(20);
        push(10);
        push(-10);
        GetMin();
        pop();
        GetMin();
    }

        static Stack<Integer> stack = new Stack<>();
        static Stack<Integer> tempStack = new Stack<>();

        public static void push(int value) {
            if (tempStack.isEmpty() || value <= tempStack.peek()) {
                tempStack.push(value);
            }
            stack.push(value);
        }

        public static void pop() {
            int temp = stack.peek();
            if (temp == tempStack.peek()) {
                tempStack.pop();
            }
            stack.pop();
        }

        public static void GetMin() {
            System.out.println("Minium element: " + tempStack.peek());
        }
    }

