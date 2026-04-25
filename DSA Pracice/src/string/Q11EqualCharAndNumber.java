package string;

public class Q11EqualCharAndNumber {
    public static void main(String[] args) {
        String s="hello12345";
        char[] arr=s.toCharArray();
        int letter=0;
        int number=0;

        for(int i=0;i<arr.length;i++){
            char ch = s.charAt(i);

            if(s.charAt(i)>='0' && s.charAt(i)<='9'){
                number++;
            }else{
                letter++;
            }
        }
        if(letter==number){
            System.out.println("true");
        }else{
            System.out.println("false");
        }
    }
}
