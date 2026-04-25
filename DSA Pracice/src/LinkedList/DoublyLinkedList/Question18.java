package LinkedList.DoublyLinkedList;

public class Question18 {
    static void main() {
        DoublyList dl=new DoublyList();
        dl.insert(10);
        dl.insert(30);
        dl.insert(60);
        dl.insert(90);
        dl.insert(90);


        dl.insertInSort(60);
        dl.DisplayFront();
        System.out.println();
        dl.DisplayRear();
    }
}
