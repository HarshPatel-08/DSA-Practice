package string;

public class Q16AllWordsArePalindrome {
    public static void main(String[] args) {
        String s="madam eye nit in";
        String[] arr=s.split(" ");

        for(int i=0;i<arr.length;i++){
            String word=arr[i];
            int left=0;
            int right=word.length()-1;
            while(left<right){
                if(word.charAt(left)!=word.charAt(right)){
                    System.out.println("Not Same");
                    return;
                }else{
                    right--;
                    left++;
                }

            }
        }
        System.out.println("True");

    }
}
