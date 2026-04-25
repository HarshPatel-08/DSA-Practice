package LeetcodePatterns.SlidingWindow;

public class Question3 {

    public static void main(String[] args) {
        String s="geeksforgeeks";
        int max=0;
        for(int i=0;i<s.length();i++){
            String sub="";
            for(int j=i;j<s.length();j++){
                char ch=s.charAt(j);
                if(sub.contains(ch+"")){
                    break;
                }
                max=Math.max(max,j-i+1);
                sub+=s.charAt(j);
            }
            System.out.println(max);
        }
    }
}
