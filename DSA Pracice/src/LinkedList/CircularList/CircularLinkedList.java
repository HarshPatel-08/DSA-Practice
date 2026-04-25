package LinkedList.CircularList;


public class CircularLinkedList {
    static void main() {
        CircularLinkList cl=new CircularLinkList();
        cl.insert(10);
        cl.insert(20);
        cl.insert(30);
        cl.insert(40);
//        cl.Display();
//        cl.IsCircularList();
        cl.ExchangeNode();
        cl.Display();
    }
}
class CircularLinkList{
    node head,tail;

    public void insert(int data) {
        node NewNode = new node(data);
        if (head == null) {
            head = tail = NewNode;
            tail.next=head;
        }
        else {
            tail.next=NewNode;
            tail=NewNode;
            tail.next=head;
        }
    }
    public void Display(){
        if(head==null){
            System.out.println("Empty List");
            return;
        }
        node curr=head;
        do{
            //1,2,3,4
            System.out.print(curr.data+" ");
            curr=curr.next;
        }while(curr!=head);
    }
    public void IsCircularList(){
        if(head==null){
            System.out.println("Not Circular List");
            return;
        }
        node curr=head.next;
        while(curr.next!=null&&curr!=head){
            curr=curr.next;
        }
        if(curr==head){
        System.out.println("Is Circular List");
        }
        else{
        System.out.println("not Circular List");
        }
    }
    public void ExchangeNode(){
        //if list is empty or one value
        if(head==null||head.next==head){
            System.out.println("Can't exchange node");
            return;
        }
        //if two value is there
        if(head.next.next==head){
            head=head.next;
        }
        node prev=null;
        node curr=head;
        //we stop prev to secondLast and curr to last
        while(curr.next!=head){
            prev=curr;
            curr=curr.next;
        }
        //swap
        curr.next=head.next;
        prev.next=head;
        head.next=curr;
        //move head pointer to last
        head=curr;

    }
}
class node{
    int data;
    node next;

    public node(int data) {
        this.data = data;
        this.next=null;
    }
}