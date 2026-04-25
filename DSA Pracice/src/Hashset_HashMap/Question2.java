package Hashset_HashMap;

import java.util.HashSet;

public class Question2 {
    static void main() {
        HashSet<Integer> st =new HashSet<>();
        int [] arr = {1,2,3,4,2,1};
        for(int i : arr){
            if(st.contains(i)){
                System.out.printf(i+" ");
            }else{
                st.add(i);
            }
        }
    }
}
