import java.util.ArrayDeque;
import java.util.Deque;

class MyQueue {

    private final Deque<Integer> inStack;
    private final Deque<Integer> outStack;

    public MyQueue() {
        inStack = new ArrayDeque<>();
        outStack = new ArrayDeque<>();
    }

    /** Push element x to the back of the queue. */
    public void push(int x) {
        inStack.push(x);
    }

    /** Removes the element from the front of the queue and returns it. */
    public int pop() {
        moveIfNeeded();
        return outStack.pop();
    }

    /** Get the front element. */
    public int peek() {
        moveIfNeeded();
        return outStack.peek();
    }

    /** Returns true if the queue is empty. */
    public boolean empty() {
        return inStack.isEmpty() && outStack.isEmpty();
    }

    private void moveIfNeeded() {
        if (outStack.isEmpty()) {
            while (!inStack.isEmpty()) {
                outStack.push(inStack.pop());
            }
        }
    }
}
