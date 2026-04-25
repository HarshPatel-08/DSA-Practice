package LinkedList.DoublyLinkedList;

public class Question23 {
    static void main() {
        DoublyList dl=new DoublyList();
        dl.insert(10);
        dl.insert(20);
        dl.insert(10);
        dl.insert(10);
        dl.insert(20);
        dl.exchangeFirstLast();
        dl.DisplayFront();
        System.out.println();
        dl.DisplayRear();


    }
}
