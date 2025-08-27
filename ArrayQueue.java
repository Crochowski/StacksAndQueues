package assignment1;

public class ArrayQueue implements Queue<Object> {
    private Object[] Q;

    // Initialise head and tail @ index 0
    private int head = 0;
    private int tail = 0;

    public ArrayQueue(int capacity) {
        // TASK 3.A.a
        // Create ArrayQueue size of provided capacity, plus 1 to account for queue size = length of q - 1
        Q = new Object[capacity + 1];
    }


    public void enqueue(Object x) {
        // TASK 3.A.b
        // If tail is one position behind head, the queue is full
        if (head - tail == 1) {
            System.out.println("Queue is full!");
        }

        // If tail is at end of array, move it to start of array
        else if (tail == (Q.length - 1)) {
            // Place element at tail of queue
            Q[tail] = x;
            tail = 0;
        }

        // Otherwise, move tail up one position
        else {
            // Place element at tail of queue
            Q[tail] = x;
            tail += 1;
        }
    }


    public Object dequeue() {
        // TASK 3.A.c
        Object x;
        // Store content of head
        x = Q[head];

        // If head == tail, queue is empty and x must be null
        if (head == tail) {
            System.out.println("Queue is empty!");
            x = null;
        }

        // If head is at end of array, move it to start of array
        if (head == (Q.length - 1)) {
            head = 0;
        }

        // Otherwise, move head up one position
        else {
            head += 1;
        }

        // Return the element
        return x;
    }


    public Object next() {
        // TASK 3.A.d
        // If the head = tail, the queue is empty
        if (head == tail) {
            System.out.println("Queue is empty!");
            return null;
        }

        else {
            // The head contains the next item in the queue
            return Q[head];
        }
    }


    public boolean empty() {
        // TASK 3.A.e
        // If head == tail, queue is empty
        return head == tail;
    }


    public static void main(String[] args) {
        Queue<Object> test = new ArrayQueue(20);
        System.out.println(test.empty());
        for (int i=0; i<10; i++) {
            test.enqueue(i+100);
        }
        System.out.println(test.empty());
        System.out.println(test.next());
        for (int i=0; i<5; i++) {
            int x = (int)test.dequeue();
            System.out.print(x + " ");
        }
        System.out.println();
        for (int i=0; i<15; i++) {
            test.enqueue(i);
        }
        while (!test.empty()) {
            int x = (int)test.dequeue();
            System.out.print(x + " ");
        }
        System.out.println();
    }
}
