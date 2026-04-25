package Hashset_HashMap;

import java.util.HashSet;

public class Question6 {
    static void main() {
        int[] arr ={1,20,1,2,12,3,14};
        int sum=15;
        HashSet<Integer> hash =new HashSet<>();
        for(int i:arr){
            if(hash.contains(sum-i)){
                System.out.print("Pair is Exists");
                return;
            }else{
                hash.add(i);
            }

        }
        System.out.print("Pair not Present");
    }
}
