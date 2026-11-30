package Queue.Assignment;

import java.util.Stack;

public class QueueUsingStacks {

    private final Stack<Integer> inStack = new Stack<>();   // for enqueue
    private final Stack<Integer> outStack = new Stack<>();  // for dequeue

    void enqueue(int x) {
        inStack.push(x);
    }

    int dequeue() {
        if (isEmpty()) throw new RuntimeException("Queue is empty");
        shift();
        return outStack.pop();
    }

    int peek() {
        if (isEmpty()) throw new RuntimeException("Queue is empty");
        shift();
        return outStack.peek();
    }

    boolean isEmpty() {
        return inStack.isEmpty() && outStack.isEmpty();
    }

    // Move elements only when outStack is empty
    private void shift() {
        if (outStack.isEmpty()) {
            while (!inStack.isEmpty()) {
                outStack.push(inStack.pop());
            }
        }
    }

    public static void main(String[] args) {
        QueueUsingStacks q = new QueueUsingStacks();
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        System.out.println("Dequeue: " + q.dequeue()); // 10
        q.enqueue(40);
        System.out.println("Dequeue: " + q.dequeue()); // 20
        System.out.println("Peek: " + q.peek());       // 30
    }
}
