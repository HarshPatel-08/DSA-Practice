package Stack;

public class Q15ImplementTwoStacksInArray {
    static void main() {
        TwoStack ts=new TwoStack(5);


        ts.push1(10);
        ts.push1(20);
        ts.push1(30);

        ts.push2(5);
        ts.push2(4);
        ts.push2(3);

        System.out.println(ts.pop1());
        System.out.println(ts.pop2());
    }
}
class TwoStack{
    int []arr;
    int top1,top2;

    public TwoStack(int n) {
        this.arr = new int[n];
        this.top1 = -1;
        this.top2 = n;
    }
    //Stack1 Push1
    void  push1(int value1){
        if(top1+1==top2){
            System.out.println("Overflow");
            return;
        }
        top1++;
        arr[top1]=value1;
    }
    //Stack2 Push2
    void  push2(int value2){
        if(top2-1==top1){
            System.out.println("Overflow");
            return;
        }
        top2--;
        arr[top2]=value2;
    }
    //Stack1 pop1
    int  pop1(){
        if(top1==-1){
            System.out.println("Underflow");
            return -1;
        }
        top1--;
        return arr[top1--];
    }
    //Stack2 pop2
    int  pop2(){
        if(top2==arr.length){
            System.out.println("Underflow");
            return -1;
        }
        top2++;
        return arr[top2];
    }
}