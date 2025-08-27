package assignment1;

public class DoubleLinkedList implements List<Object> {

    // initialise head + tail fields
    public ListNode head;
    public ListNode tail;

    private class ListNode {

        public ListNode(Object x) {
            key = x;
        }
        public Object key;
        public ListNode prev = null;
        public ListNode next = null;

    }


    public DoubleLinkedList()
    {
        // TASK 1.A
        // An empty list where head and tail are both null
        this.head = null;
        this.tail = null;
    }


    public void prepend(Object x) {
        // TASK 1.B
        // Create new node
        ListNode node = new ListNode(x);
        // If the head is null, this node is now the head
        if (head == null) {
            head = node;
            // the tail also points to the node, as it is the only node
            tail = node;
        }

        else {
            // Point the node to the head
            node.next = head;
            // Point the head to the new node
            head.prev = node;
            // Make the new node the new head
            head = node;
        }
    }


    public Object getFirst() {
        // TASK 1.C
        // Display message if list is empty
        if (head == null) {
            System.out.println("List is empty!");
            // If head is null there is no head.key, so return null
            return null;
        }

        else {
            // The first element is in the head, so return it
            return head.key;
        }
    }


    public void deleteFirst() {
        // Display message if list is empty, and do nothing else
        if (head == null) {
            System.out.println("List is empty!");
        }

        else {
            // Make the next node the new head
            head = head.next;

            // if the list is now not empty, remove pointer to old head (delete it)
            if (head != null) {
                head.prev = null;
            }

            // If list is empty, the head pointer is now gone, but the tail pointer remains, So remove it.
            else {
                tail = null;
            }
        }
    }


    public void append(Object x) {
        // TASK 1.E
        // Create a new node
        ListNode node = new ListNode(x);

        // If the list is empty, the new node is the head and the tail
        if (head == null && tail == null) {
            head = node;
            tail = node;
        }

        else {
            // Point the tail to the new node
            tail.next = node;
            // Point the new node to the tail
            node.prev = tail;
            // Make the new node the tail
            tail = node;
        }
    }


    public Object getLast() {
        // TASK 1.F
        if (tail == null) {
            System.out.println("List is empty!");
            // If tail is null there is no tail.key, so return null
            return null;
        }

        else {
            // The last element is in the tail, so return it
            return tail.key;
        }
    }


    public void deleteLast() {
        // TASK 1.G
        // Display message if list is empty, and do nothing else
        if (tail == null) {
            System.out.println("List is empty!");
        }

        else {
            // Make previous node the new tail
            tail = tail.prev;

            // If the list is not empty
            if (tail != null) {
                // Remove pointer to old tail
                tail.next = null;
            }

            else {
                // If the tail is null, the list should be empty, so remove the head pointer
                head = null;
            }
        }
    }


    public boolean empty() {
        // TASK 1.H
        // If there is no head and no tail, the list is empty
        return head == null && tail == null;
    }


    public static void main(String[] args) {
        List<Object> test = new DoubleLinkedList();
        System.out.println(test.empty());
        for (int i=0; i<10; i++) {
            test.prepend(i + 100);
        }
        System.out.println(test.empty());
        for (int i=0; i<5; i++) {
            int x = (int)test.getFirst();
            System.out.print(x + " ");
            test.deleteFirst();
        }
        System.out.println();
        for (int i=0; i<10; i++) {
            test.append(i + 200);
        }
        while (!test.empty()) {
            int x = (int)test.getLast();
            System.out.print(x + " ");
            test.deleteLast();
        }
    }
}
