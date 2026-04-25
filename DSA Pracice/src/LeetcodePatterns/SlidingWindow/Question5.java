package LeetcodePatterns.SlidingWindow;

import java.util.HashMap;

public class Question5 {

    public static void main(String[] args) {
//        Longest Substring With At Most K Distinct Characters

        String s="abcbbbbcccbdddadacb";
        int r=0,l=0,max=0;
        int k=2;
        int n=s.length();
        HashMap<Character,Integer> map= new HashMap<>();
        while(r<n){
            char ch= s.charAt(r);
            if(map.containsKey(ch)){
                map.put(ch,map.get(ch)+1);
            }else{
                map.put(ch,1);
            }
            if(map.size()>k){
                map.put(s.charAt(l),map.get(s.charAt(l))-1);
                if(map.get(s.charAt(l))==0){
                    map.remove(s.charAt(l));
                }
                l++;
            }
            if(map.size()<=k){
                max=Math.max(max,r-l+1);
            }
            r++;
        }
        System.out.println(max);
    }
}
