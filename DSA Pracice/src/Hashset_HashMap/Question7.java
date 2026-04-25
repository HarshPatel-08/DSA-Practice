package Hashset_HashMap;

import java.util.HashMap;
import java.util.Map;

public class Question7 {
    static void main() {
        int [] arr = {3,2,3};
        HashMap<Integer,Integer> map=new HashMap<>();

        for(int i:arr){
            if(map.containsKey(i)){
                int freq=map.get(i)+1;
                map.put(i,freq);
            }else{
                map.put(i,1);
            }
        }
        int maxKey=Integer.MIN_VALUE;
        int maxVal=Integer.MIN_VALUE;
        for(Map.Entry<Integer,Integer> i: map.entrySet()){
            if(i.getValue()>maxVal){
                maxKey=i.getKey();
                maxVal= i.getValue();
            }
        }
        System.out.println(maxKey+" : "+maxVal);
    }
}
