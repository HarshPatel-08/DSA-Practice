package LinkedList.DoublyLinkedList;

public class Question17 {
    static void main() {
        DoublyList dl=new DoublyList();
        dl.insert(10);
        dl.insert(20);
        dl.insert(30);
        dl.insert(40);
        dl.insert(50);
        dl.ReverseNode();
        dl.DisplayFront();
        System.out.println();
        dl.DisplayRear();
    }
}
