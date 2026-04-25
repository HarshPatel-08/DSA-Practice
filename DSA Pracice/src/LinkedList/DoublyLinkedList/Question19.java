package LinkedList.DoublyLinkedList;

public class Question19 {
    static void main() {
        DoublyList dl=new DoublyList();
        dl.insert(10);
        dl.insert(20);
        dl.insert(30);
        dl.insert(30);
        dl.insert(30);

        dl.RemoveDuplicateSorted();
        dl.DisplayFront();
        System.out.println();
        dl.DisplayRear();

    }
}
