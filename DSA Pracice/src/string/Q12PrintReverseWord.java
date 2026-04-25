package string;

public class Q12PrintReverseWord {
    public static void main(String[] args) {
        String s= "hello i am good";
        int last=0;int n=s.length()-1;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)==' '||i==n){
                int j=i;
                while(j>=last){
                    System.out.print(s.charAt(j));
                    j--;
                }
                if (i != n) System.out.print(" ");
                last=i+1;
            }
        }

    }
}
