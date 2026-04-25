package Hashset_HashMap;

import java.util.HashSet;

public class Question1 {
    static void main() {
        HashSet<Integer> hash = new HashSet<>();
        int [] arr= {1,2,3,4,1,2,6};
        for (int j : arr) {
            hash.add(j);
        }
        for(int ele : hash){
            System.out.print(ele+" ");
        }
    }
}
