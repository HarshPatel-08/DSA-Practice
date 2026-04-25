package Stack;

public class Q1ImplementStack {
    public static void main(String[] args) {
        int [] stack = new int[5];
        int top=-1;
        top=push(stack,top,10);
        top=push(stack,top,20);
        top=push(stack,top,30);
        top=push(stack,top,40);
        top=push(stack,top,50);
        top=pop(stack,top);
        top=pop(stack,top);
        top=push(stack,top,100);
        top=pop(stack,top);
        peek(stack,top);
        System.out.println(IsEmpty(top));


    }
    private static boolean IsEmpty(int top){

        return top == -1;
    }

    private static void peek(int []stack,int top){
        System.out.println(stack[top]);
    }
    private static int pop(int [] stack,int top){
        if(top==-1){
            System.out.println("Stack Underflow");
            return top;
        }
        System.out.println(stack[top]);
        top--;
        return top;
    }
    private static int push(int [] stack ,int top ,int value ){
        if(top==stack.length-1){
            System.out.println("Stack Overflow");
            return top;
        }
        top++;
        stack[top]=value;
        return top;

    }
}
