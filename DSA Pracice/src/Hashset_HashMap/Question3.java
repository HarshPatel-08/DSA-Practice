package Hashset_HashMap;


import java.util.HashSet;

public class Question3 {
    static void main() {
        int [] arr = {1,2,3,4,5,2,1};
        HashSet<Integer> set=new HashSet<>();
        HashSet<Integer> set2=new HashSet<>();

        for(int i:arr){
            if(set.contains(i)){
                set2.add(i);
            }else{
                set.add(i);
            }
        }
        for(int i:arr){
            if(!set2.contains(i)){
                System.out.print(i);
            }
        }
    }
}
