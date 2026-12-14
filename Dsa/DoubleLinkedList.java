
class Node {
    int data;
    Node prev, next;

    Node(int d) {
        data = d;
        prev = null;
        next = null;
    }
}
class DLL {
    Node head, tail;

    // Insert at End
    void insert(int d) {
        Node newNode = new Node(d);
        if (head == null) {
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        newNode.prev = tail;
        tail = newNode;
    }

    // Forward Traversal
    void printForward() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " <-> ");
            temp = temp.next;
        }
        System.out.println("Null");
    }

    // Backward Traversal
    void printBackward() {
        Node temp = tail;
        while (temp != null) {
            System.out.print(temp.data + " <-> ");
            temp = temp.prev;
        }
        System.out.println("Null");
    }

    // Insert at Beginning
    void insertAtBegining(int d) {
        Node newNode = new Node(d);
        if (head == null) {
            head = tail = newNode;
            return;
        }
        newNode.next = head;
        head.prev = newNode;
        head = newNode;
    }

    // Insert at Position (1-based)
    void insertAtMiddle(int pos, int d) {
        if (pos < 1) {
            System.out.println("Invalid position");
            return;
        }
        if (pos == 1) {
            insertAtBegining(d);
            return;
        }
        Node temp = head;
        for (int i = 1; i < pos - 1 && temp != null; i++) {
            temp = temp.next;
        }
        if (temp == null) {
            System.out.println("Invalid position");
            return;
        }
        Node newNode = new Node(d);
        newNode.next = temp.next;
        newNode.prev = temp;
        if (temp.next != null) {
            temp.next.prev = newNode;
        } else {
            tail = newNode;
        }
        temp.next = newNode;
    }

    // Delete at Beginning
    void deleteAtBegining() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        if (head == tail) {
            head = tail = null;
            return;
        }
        head = head.next;
        head.prev = null;
    }

    // Delete at End
    void deleteAtEnd() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        if (head == tail) {
            head = tail = null;
            return;
        }
        tail = tail.prev;
        tail.next = null;
    }

    // Delete at Position (1-based)
    void deleteAtMiddle(int pos) {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        if (pos < 1) {
            System.out.println("Invalid position");
            return;
        }
        if (pos == 1) {
            deleteAtBegining();
            return;
        }
        Node temp = head;
        for (int i = 1; i < pos && temp != null; i++) {
            temp = temp.next;
        }
        if (temp == null) {
            System.out.println("Invalid position");
            return;
        }
        if (temp == tail) {
            deleteAtEnd();
            return;
        }
        temp.prev.next = temp.next;
        temp.next.prev = temp.prev;
    }
}

public class DoubleLinkedList {
    public static void main(String[] args) {

        DLL list = new DLL();

        list.insert(10);
        list.insert(20);
        list.insert(30);
        list.insert(40);

        System.out.println("Forward:");
        list.printForward();

        System.out.println("Backward:");
        list.printBackward();

        System.out.println("\nInsert at Beginning:");
        list.insertAtBegining(5);
        list.printForward();

        System.out.println("\nInsert at Position 2:");
        list.insertAtMiddle(2, 25);
        list.printForward();

        System.out.println("\nDelete at Beginning:");
        list.deleteAtBegining();
        list.printForward();

        System.out.println("\nDelete at End:");
        list.deleteAtEnd();
        list.printForward();

        System.out.println("\nDelete at Position 2:");
        list.deleteAtMiddle(2);
        list.printForward();
    }
}
