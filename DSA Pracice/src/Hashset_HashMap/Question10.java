package Hashset_HashMap;

import java.util.HashMap;
import java.util.Map;

public class Question10 {
    public static void main(String[] args) {
        LRUCache n1 = new LRUCache(4);

        n1.put(1, 2);
        n1.put(2, 4);
        n1.put(3, 1);
        n1.put(4, 1);

        System.out.println(n1.get(1)); // 2

        n1.put(5, 10); // removes key 2
        System.out.println(n1.get(2)); // -1
    }

    static class LRUCache {

        private static class node {
            int key;
            int value;
            node next;
            node prev;

            public node(int key, int value) {
                this.key = key;
                this.value = value;
            }
        }

        private int capacity;
        private Map<Integer, node> map;
        private node head;
        private node tail;

        public LRUCache(int capacity) {
            this.capacity = capacity;
            this.map = new HashMap<>();
        }

        // add node at head
        private void addToHead(node Node) {
            Node.prev = null;
            Node.next = head;

            if (head != null) {
                head.prev = Node;
            }

            head = Node;

            if (tail == null) {
                tail = head;
            }
        }

        // remove node from DLL
        private void removeNode(node Node) {
            if (Node == null) return;

            if (Node == head && Node == tail) {
                head = tail = null;
            }
            else if (Node == head) {
                head = head.next;
                head.prev = null;
            }
            else if (Node == tail) {
                tail = tail.prev;
                tail.next = null;
            }
            else {
                Node.prev.next = Node.next;
                Node.next.prev = Node.prev;
            }
        }

        // move node to head
        private void moveToHead(node Node) {
            removeNode(Node);
            addToHead(Node);
        }

        // remove least recently used (tail)
        private void removeTail() {
            if (tail == null) return;
            map.remove(tail.key);
            removeNode(tail);
        }

        public int get(int key) {
            if (!map.containsKey(key)) {
                return -1;
            }
            node Node = map.get(key);
            moveToHead(Node);
            return Node.value;
        }

        public void put(int key, int value) {
            if (map.containsKey(key)) {
                node Node = map.get(key);
                Node.value = value;
                moveToHead(Node);
            }
            else {
                node Newnode = new node(key, value);
                map.put(key, Newnode);
                addToHead(Newnode);

                if (map.size() > capacity) {
                    removeTail();
                }
            }
        }
    }
}
