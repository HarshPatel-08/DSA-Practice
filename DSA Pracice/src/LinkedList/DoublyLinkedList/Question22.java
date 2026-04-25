package LinkedList.DoublyLinkedList;

public class Question22 {
    static void main() {
        DoublyList dl=new DoublyList();
        dl.insert(10);
        dl.insert(20);
        dl.insert(10);
        dl.insert(10);
        dl.insert(20);

        dl.removeDuplicatesUnSort();
        dl.DisplayFront();
        System.out.println();
        dl.DisplayRear();

    }
}
