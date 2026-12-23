import java.util.LinkedList;
import java.util.Queue;

class MyStack {
    private Queue<Integer> q1; // main queue — top of stack is at front
    private Queue<Integer> q2; // helper queue

    public MyStack() {
        q1 = new LinkedList<>();
        q2 = new LinkedList<>();
    }

    // Push element x onto stack. O(1)
    public void push(int x) {
        q1.offer(x);
    }

    // Removes the element on top of the stack and returns it. O(n)
    public int pop() {
        // Move all but the last element from q1 → q2
        while (q1.size() > 1) {
            q2.offer(q1.poll());
        }
        int top = q1.poll();          // last element = stack top
        Queue<Integer> temp = q1;     // swap so q1 is again the main queue
        q1 = q2;
        q2 = temp;
        return top;
    }

    // Get the top element. O(n)
    public int top() {
        while (q1.size() > 1) {
            q2.offer(q1.poll());
        }
        int top = q1.poll();
        q2.offer(top);                // put it back
        Queue<Integer> temp = q1;
        q1 = q2;
        q2 = temp;
        return top;
    }

    public boolean empty() {
        return q1.isEmpty();
    }
}
