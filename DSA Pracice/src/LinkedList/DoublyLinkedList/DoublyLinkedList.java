package LinkedList.DoublyLinkedList;

public class DoublyLinkedList {
    public static void main(String[] args) {
    }
}

class DoublyList {
    node head, tail;

    public void insert(int data) {
        node NewNode = new node(data);
        if (head == null) {
            head = tail = NewNode;
        } else {
            tail.next = NewNode;
            NewNode.prev = tail;
            tail = NewNode;
        }
    }

    public void DisplayFront() {
        if (head == null) {
            System.out.println("Empty List");
            return;
        }
        node ptr = head;
        while (ptr != null) {
            System.out.print(ptr.data + " ");
            ptr = ptr.next;
        }
    }

    public void DisplayRear() {
        if (tail == null) {
            System.out.println("Empty List");
            return;
        }
        node ptr = tail;
        while (ptr != null) {
            System.out.print(ptr.data + " ");
            ptr = ptr.prev;
        }
    }

    public void delete(int value) {

        //  Empty list
        if (head == null) {
            System.out.println("Empty list");
            return;
        }

        node curr = head;

        // search value
        while (curr != null && curr.data != value) {
            curr = curr.next;
        }

        // value not found
        if (curr == null) {
            System.out.println("Not found");
            return;
        }

        //  Only ONE node in list
        if (head == tail) {     // single node case
            head = tail = null;
            return;
        }

        //  Delete HEAD (more than one node)
        if (curr == head) {
            head = head.next;
            head.prev = null;
            return;
        }

        //  Delete TAIL (more than one node)
        if (curr == tail) {
            tail = tail.prev;
            tail.next = null;
            return;
        }

        // ️ Delete MIDDLE node
        curr.prev.next = curr.next;
        curr.next.prev = curr.prev;
    }


    public void findPair(int sum) {
        node left = head;
        node right = tail;

        while (left != right) {
            int pairSum = left.data + right.data;
            if (pairSum == sum) {
                System.out.println(left.data);
                System.out.println(right.data);

                return;
            }
            if (pairSum > sum)
                right = right.prev;
            else
                left = left.next;
        }
        System.out.println("False");
    }

    public void ReverseNode() {
        node curr = head;
        node temp = null;

        while (curr != null) {
            temp = curr.prev;
            curr.prev = curr.next;
            curr.next = temp;
            curr = curr.prev;
        }

        temp = head;
        head = tail;
        tail = temp;
    }

    public void insertInSort(int value) {
        node NewNode = new node(value);

        if (head == null) {
            head = tail = NewNode;
            return;
        }

        if (value <= head.data) {
            NewNode.next = head;
            head.prev = NewNode;
            head = NewNode;
            return;
        }

        if (value >= tail.data) {
            tail.next = NewNode;
            NewNode.prev = tail;
            tail = NewNode;
            return;
        }

        node left = head;
        node right = head.next;

        while (right != null) {
            if (value >= left.data && value <= right.data) {
                left.next = NewNode;
                NewNode.next = right;
                right.prev = NewNode;
                NewNode.prev = left;
                return;
            }
            left = right;
            right = right.next;
        }
    }

    public void RemoveDuplicateSorted() {
        if (head == null) {
            System.out.println("empty");
            return;
        }

        node prev = head;

        while (prev != null && prev.next != null) {
            node ptr = prev.next;
            while (ptr != null && ptr.data == prev.data) {
                ptr = ptr.next;
            }
            prev.next = ptr;
            if (ptr != null) {
                ptr.prev = prev;
            } else {
                tail = prev;
            }
            prev = prev.next;
        }
    }

    public void DeleteByNode(node ptr) {
        if (ptr == null) {
            System.out.println("can't delete");
            return;
        }

        if (ptr == head && ptr == tail) {
            head = tail = null;
            return;
        }

        if (ptr == head) {
            head = ptr.next;
            head.prev = null;
            return;
        }

        if (ptr == tail) {
            tail = ptr.prev;
            tail.next = null;
            return;
        }

        ptr.prev.next = ptr.next;
        ptr.next.prev = ptr.prev;
    }

    public void removeDuplicatesUnSort() {
        node current = head;

        while (current != null) {
            node fast = current.next;
            while (fast != null) {
                if (current.data == fast.data) {

                    if (fast == tail) {
                        tail = fast.prev;
                        tail.next = null;
                    } else {
                        fast.prev.next = fast.next;
                        fast.next.prev = fast.prev;
                    }
                }
                fast = fast.next;
            }
            current = current.next;
        }
    }

    public void exchangeFirstLast() {

        if (head == null || head.next == head) {
            return;
        }

        node first = head;
        node last = head.prev;   // tail in circular doubly list
        node second = head.next;
        node beforeLast = last.prev;

        // link beforeLast to first
        beforeLast.next = first;
        first.prev = beforeLast;

        // link last to second
        last.next = second;
        second.prev = last;

        // link first to head position
        first.next = last;
        last.prev = first;

        // make last the new head
        head = last;
    }
}

class node {
    int data;
    node next;
    node prev;

    public node(int data) {
        this.data = data;
    }
}
