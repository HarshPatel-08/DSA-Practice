package string;

public class Q8FrequencyOfChar {
    public static void main(String[] args) {
        String s= "hello i am good";
        int [] arr = new int[128];
        for(int i=0;i<s.length();i++){
            char Ascii =s.charAt(i);
            arr[Ascii]=arr[Ascii]+1;
        }

        for(int i=0;i<128;i++){
            if(arr[i]>0){
                System.out.println((char) i +"-"+arr[i]);
            }
        }
    }
}
