package Hashset_HashMap;

import java.util.LinkedList;

public class Question9 {
    public static void main(String[] args) {

        HashMap2<Integer,Integer> hash= new HashMap2<>();
        hash.put(1,0);
        hash.put(1,1);
        hash.put(1,2);
        hash.put(3,1);
        System.out.println(hash.get(3));

    }

    static class HashMap2<K,V> {
        private class node {
            K key;
            V value;

            public node(K key, V value) {
                this.key = key;
                this.value = value;
            }
        }

        private int n;
        private int N;
        private LinkedList<node> bucket[];

        @SuppressWarnings("unchecked")
        public HashMap2() {
            this.N = 10;
            this.bucket = new LinkedList[10];
            for(int i=0;i<10;i++){
                this.bucket[i]=new LinkedList<>();
            }
        }

        private int hashFunction(K key) {
            int bi =key.hashCode();
            return Math.abs(bi) % N;
        }

        private int searchLl(K key,int bi){
            LinkedList<node> ll = bucket[bi];
            for(int i=0;i<ll.size();i++){
                if(ll.get(i).key.equals(key)){
                    return i;
                }
            }
            return -1;
        }

        private void rehash() {
            LinkedList<node>[] oldBucket = bucket;

            N = N * 2;
            bucket = new LinkedList[N];
            for (int i = 0; i < N; i++) {
                bucket[i] = new LinkedList<>();
            }

            n = 0;
            for (LinkedList<node> ll : oldBucket) {
                for (node nd : ll) {
                    put(nd.key, nd.value);
                }
            }
        }

        public void put(K key,V value) {
            int bi = hashFunction(key);
            int di = searchLl(key, bi);

            if (di == -1) {
                bucket[bi].add(new node(key, value));
                n++;
            } else {
                node data = bucket[bi].get(di);
                data.value = value;
            }

            double lambda= (double) n/N;
            if(lambda>2.0){
                rehash();
            }
        }
        public V get(K key){
            int bi=hashFunction(key);
            int di=searchLl(key,bi);
            if(di==-1){
                return null;
            }else{
                node data =bucket[bi].get(di);
                return data.value;
            }
        }

    }
}