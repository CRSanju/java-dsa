package LinkedList;

public class LinkedList {
    Node head = null;

    public void insert(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
    }

    public void insertFront(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    public void deleteFront() {
        if (head == null) {
            return;
        }
        head = head.next;
    }

    public void deleteLast() {
        if (head == null) {
            return;
        }
        if (head.next == null) {
            head = null;
            return;
        }

        Node temp = head;
        while (temp.next.next != null) {
            temp = temp.next;
        }
        temp.next = null;
    }

    public int size() {
        int count = 0;
        Node temp = head;

        while (temp != null) {
            count++;
            temp = temp.next;
        }

        return count;
    }

    public void insertAt(int index, int data) {
        Node newNode = new Node(data);
        if (index < 0) {
            return;
        }

        if (index == 0) {
            insertFront(data);
            return;
        }

        if (head == null) {
            return;
        }

        Node temp = head;
        for (int i = 0; i < index - 1; i++) {
            if (temp == null) {
                return;
            }
            temp = temp.next;
        }

        if (temp == null) {
            return;
        }

        newNode.next = temp.next;
        temp.next = newNode;
    }

    public void deleteAt(int index) {
        if (index < 0) {
            return;
        }

        if (index == 0) {
            deleteFront();
            return;
        }

        Node temp = head;
        for (int i = 0; i < index - 1; i++) {
            if (temp == null || temp.next == null) {
                return;
            }
            temp = temp.next;
        }
        if (temp.next == null) {
            return;
        }

        temp.next = temp.next.next;
    }

    public void printlList() {
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public void printAtIndex(int index) {
        Node temp = head;
        for (int i = 0; i <= index; i++) {

            if (temp == null) {
                return;
            }

            if (i == index) {
                System.out.println(temp.data + " ");
            }
            temp = temp.next;
        }
    }
}
