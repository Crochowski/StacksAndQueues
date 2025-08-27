package assignment1;

public class ArrayStack implements Stack<Object> {
    private Object[] S;

    // Initialise top @ -1 to place it before first item in the stack
    private int top = -1;

    public ArrayStack(int capacity) {
        // TASK 2.A.a
        // Create ArrayStack size of provided capacity
        S = new Object[capacity];
    }


    public void push(Object x) {
        // TASK 2.A.b
        // If the stack is full, do not push, there is a stack overflow
        if (top == (S.length - 1)) {
            System.out.println("Stack Overflow!");
        }
        else {
            // Otherwise, push the item on the top of the stack
            top += 1;
            S[top] = x;
        }
    }


    public Object pop() {
        // TASK 2.A.c
        Object x;
        // If the stack is empty, nothing can be popped, i.e. stack underflow
        if (top == -1) {
            System.out.println("Stack Underflow!");
            x = null;
        }

        else {
            // Otherwise, remove element from the stack
            x = S[top];
            top -= 1;
        }
        // return the element
        return x;
    }


    public Object peek() {
        // TASK 2.A.d
        // If top = -1, the stack is empty
        if (top == -1) {
            System.out.println("Stack is empty!");
            return null;
        }

        // Otherwise, return the element
        else {
            return S[top];
        }
    }


    public boolean empty() {
        // TASK 2.A.e
        // If the stack is empty, return true. Otherwise, return false
        return top == -1;
    }


    public static void main(String[] args) {
        Stack<Object> test = new ArrayStack(20);
        System.out.println(test.empty());
        for (int i=0; i<10; i++) {
            test.push(i+100);
        }
        System.out.println(test.empty());
        System.out.println(test.peek());
        for (int i=0; i<5; i++) {
            int x = (int)test.pop();
            System.out.print(x + " ");
        }
        System.out.println();
        for (int i=0; i<15; i++) {
            test.push(i);
        }
        while (!test.empty()) {
            int x = (int)test.pop();
            System.out.print(x + " ");
        }
        System.out.println();
    }
}
