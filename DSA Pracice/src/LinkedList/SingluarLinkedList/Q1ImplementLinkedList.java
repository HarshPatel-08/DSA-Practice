package LinkedList.SingluarLinkedList;

import java.util.Stack;

public class Q1ImplementLinkedList {
    static void main() {
        linkedList ll=new linkedList();
        ll.insert(10);
        ll.insert(40);
        ll.insert(20);
        ll.insert(10);
        ll.insert(40);
        ll.insert(30);
        ll.insert(20);
//        ll.RemoveDuplicate();
        ll.RemoveDuplicateUnsorted();
//        ll.ReverseNode();
        ll.display();
//        ll.printNthNode(4);
//        ll.printNEnd(4);
//        ll.deleteByNode(ll.head.next.next);
//        ll.display();
//        ll.printMiddleNode();
//        ll.isLoop();
//        System.out.println(ll.LoopLength());

    }

}

class linkedList{
    node head,tail;

    public  void display(){
        node curr=head;
        while(curr!=null){
            System.out.print(curr.data +" ");
            curr=curr.next;
        }
    }
    public void find(int value){
        node curr=head;
        while (curr!=null){
            if(curr.data==value){
                System.out.println("Present");
                return;
            }
            curr=curr.next;
        }
        System.out.println("Not Present");
    }
    public void update(int oValue,int nValue){
        node curr=head;
        while(curr!=null){
            if(curr.data==oValue) {
                curr.data = nValue;
            }
            curr=curr.next;
        }
    }
    public void insert(int data) {
        node newNode= new node(data);
        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
    }
    public void PrintReverse() {
        Stack<Integer>st=new Stack<>();
        node curr=head;
        while(curr!=null){
            st.push(curr.data);
            curr=curr.next;
        }
        while(!st.isEmpty()){
            System.out.print(st.pop()+" ");
        }
    }
    public void ReverseNode() {
        node prev=null;
        node curr = head;
        node next;

        while(curr!=null){
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        head=prev;
    }

    public void delete(int value){
        if (head == tail && head.data == value){
            head = tail = null;
        }else if (head.data == value){
            node temp = head;
            head = head.next;
            temp.next = null;
            delete(value);
        }else {
            node curr = head;
            while (curr.next != null && curr.next.data != value) {
                curr = curr.next;
            }
            if (curr.next == null) {
                System.out.println("value not found");
                return;
            }
            if (curr.next == tail) {
                curr.next = null;
                tail = curr;
            } else {
                node temp = curr.next;
                curr.next = curr.next.next;
                temp.next = null;
            }
            delete(value);
        }
    }
    public  int length(){
    int count=0;
    node curr=head;
    while(curr!=null){
        count++;
        curr=curr.next;
    }
    return count;
    }

    void printNthNode(int n) {
        //n less than equal to 0 is there then value not found.
        if (n <= 0) {
            System.out.println("Not Found");
            return;
        }
        node ptr = head;
        //we reach to value use of n and n-- to 1 bCoz head is on 1.
        while (n > 1 && ptr != null) {
            ptr = ptr.next;
            n--;
        }
        // if ptr reached null then value not found.
        if (ptr != null) {
            System.out.println(ptr.data);
        } else {
            System.out.println("Not Found");
        }
    }
    void printNEnd(int n){
        if (head == null || n <= 0) {
            System.out.println("Value not found");
            return;
        }

        node fast=head;
        node slow=head;

        while(n>0 && fast!=null){
            fast=fast.next;
            n--;
        }
        // n was greater than length
        if (n > 0) {
            System.out.println("Value not found");
            return;
        }
        while(fast!=null){
            fast=fast.next;
            slow=slow.next;
        }
        if(slow!=null && n==0){
            System.out.println(slow.data);
        }else{
            System.out.println("Value not found");
        }
    }
    void deleteByNode(node ptr) {
        if (ptr ==null || ptr.next == null) {
            System.out.println("You can't delete this node");
            return;
        }
        ptr.data = ptr.next.data;
        ptr.next = ptr.next.next;
    }
    void printMiddleNode(){
        node fast=head;
        node slow=head;
        if(fast==null){
            System.out.println("LinkedList Empty");
            return;
        }
        while(fast!=null &&fast.next!=null){
            fast=fast.next.next;
            slow=slow.next;
        }
        System.out.println(slow.data);
    }
    public void isLoop(){
        node fast=head;
        node slow=head;
        while(fast!=null && fast.next!=null){
            fast=fast.next.next;
            slow=slow.next;
            if(fast==slow){
                System.out.println("Loop");
                return;
            }
        }
        System.out.println("not loop");
    }
    public int LoopLength(){
        node fast=head;
        node slow=head;
        while(fast!=null && fast.next!=null){
            fast=fast.next.next;
            slow=slow.next;
            if(fast==slow){
                fast=fast.next;
                int count=1;
                while(fast!=slow){
                    count++;
                    fast=fast.next;
                }
                return count;
            }
        }
        return 0;
    }
    public void RemoveDuplicateSorted(){
        node prev=head;
        node ptr=prev.next;
        while(ptr!=null){
            if(ptr.data==prev.data){
                ptr=ptr.next;
                continue;

            }else {
                prev.next = ptr;
                prev = ptr;
                ptr = ptr.next;
            }

        }
        prev.next=null;
    }
    public void RemoveDuplicateUnsorted(){
        node curr =head;
        while(curr!=null){
            node Duplicate=curr;
            while(Duplicate.next!=null){
                if(Duplicate.next.data==curr.data){
                    Duplicate.next=Duplicate.next.next;
                }else{
                    Duplicate=Duplicate.next;
                }
            }
            curr=curr.next;
        }
    }
}

class node{
    int data;
    node next;

    public node(int data){
        this.data=data;
        this.next=null;
    }
}
