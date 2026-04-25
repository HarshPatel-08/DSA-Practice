package Hashset_HashMap;

import java.util.HashMap;
import java.util.Map;

public class Question5 {
    static void main() {
        HashMap<Integer,Integer> Hash = new HashMap<>();
        int [] arr = {1,2,3,4,5,2,1};
        for(int i : arr){
            if(Hash.containsKey(i)){
                int freq=Hash.get(i);
                Hash.put(i,freq+1);
            }else{
                Hash.put(i,1);
            }
        }

        for(Map.Entry <Integer,Integer> e : Hash.entrySet()) {
            System.out.println(e.getKey()+":"+e.getValue());
        }
    }
}
