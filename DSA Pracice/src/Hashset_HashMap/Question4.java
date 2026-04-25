package Hashset_HashMap;

import java.util.HashSet;

public class Question4 {
    static void main() {
        int [] arr1 = {1,2,3,4,5,2,1};
        int [] arr2 = {1,2,3,4,1};
        HashSet<Integer> set1=new HashSet<>();

        for(int i:arr1){
            set1.add(i);
        }
        for(int i:arr2){
            if(!set1.contains(i)){
                System.out.print("Not subset");
                return;
            }
        }
        System.out.print("subset");
    }
}
