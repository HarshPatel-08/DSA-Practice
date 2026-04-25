package Hashset_HashMap;

import java.util.HashMap;
import java.util.Map;

public class Question8 {
    static void main() {
        int [] arr = {1,2,3,4,5,2,1,1};
        int [] arr2 = {1,2,3,4,5,2,1,2};
        if(arr.length!=arr2.length){
            System.out.println("Not Equal");
            return;
        }
        HashMap<Integer,Integer> hash1 =new HashMap<>();
        for(int i:arr){
            if(hash1.containsKey(i)){
                int freq= hash1.get(i)+1;
                hash1.put(i,freq);
            }else{
                hash1.put(i,1);
            }
        }
        for(int i:arr2) {
            if (!(hash1.containsKey(i))) {
                System.out.println("not equal");
                return;
            } else {
                hash1.put(i, hash1.get(i) - 1);
            }
        }
        for(Map.Entry<Integer,Integer> i:hash1.entrySet()){
            if(i.getValue()>0){
                System.out.println("Not equal");
                return;
            }
        }
        System.out.println("Equal");
    }
}
