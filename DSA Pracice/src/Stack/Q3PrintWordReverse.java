package Stack;

public class Q3PrintWordReverse {
    public static void main(String[] args) {
        String s="hello i am good";
        char[] arr = new char[s.length()];
        int top=-1;
        int n=s.length()-1;

        for(int i=0;i<s.length();i++){
            //push value
            if(s.charAt(i)!=' '){
                top = push(arr, top, s.charAt(i));
            }
            //pop value
            if(s.charAt(i)==' ' || i==n){
                while(!IsEmpty(top)){
                    top = pop(arr, top);
                }
                if(i!=n){
                    System.out.print(" ");
                }
            }

        }
    }
    private static boolean IsEmpty(int top){
        return top==-1;
    }
    private static int pop(char[] arr,int top){
        System.out.print(arr[top]);
        top--;
        return top;
    }
    private static int push(char [] arr,int top,char Value){
        top++;
        arr[top]=Value;
        return top;
    }
}
