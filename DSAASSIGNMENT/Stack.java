/**
 * Stack (LIFO) implemented using a manually created singly linked list.
 * The head of the list is the top of the stack, so push/pop are O(1).
 */
public class Stack {
    // Value returned by pop()/peek() when the stack is empty.
    public static final int EMPTY = Integer.MIN_VALUE;

    private Node top;   // reference to the top node
    private int size;   // number of elements

    public Stack() {
        top = null;
        size = 0;
    }

    /** Inserts an element at the top of the stack. O(1) */
    public void push(int data) {
        Node newNode = new Node(data);
        newNode.next = top;   // new node points to the old top
        top = newNode;        // new node becomes the top
        size++;
        System.out.println(data + " inserted");
    }

    /** Removes and returns the top element. Prints "Stack Underflow" if empty. O(1) */
    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow");
            return EMPTY;
        }
        int value = top.data;
        top = top.next;       // move top down; old node is garbage collected
        size--;
        System.out.println(value + " removed");
        return value;
    }

    /** Returns the top element without removing it. O(1) */
    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return EMPTY;
        }
        return top.data;
    }

    /** Checks whether the stack is empty. O(1) */
    public boolean isEmpty() {
        return top == null;
    }

    /** Returns the number of elements. O(1) */
    public int size() {
        return size;
    }

    /** Displays elements from top to bottom, e.g. 30 -> 20 -> 10. O(n) */
    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }
        Node current = top;
        StringBuilder sb = new StringBuilder();
        while (current != null) {
            sb.append(current.data);
            if (current.next != null) sb.append(" -> ");
            current = current.next;
        }
        System.out.println(sb);
    }

    /**
     * Returns the middle element using the slow/fast pointer technique (single pass).
     * For an even number of elements, the second of the two middle elements
     * (counting from the top) is returned. O(n)
     */
    public int findMiddle() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return EMPTY;
        }
        Node slow = top, fast = top;
        while (fast != null && fast.next != null) {
            slow = slow.next;          // moves 1 step
            fast = fast.next.next;     // moves 2 steps
        }
        return slow.data;
    }

    // ---- Silent helpers used by the challenge solutions (no console output) ----

    int popQuiet() {
        if (isEmpty()) return EMPTY;
        int value = top.data;
        top = top.next;
        size--;
        return value;
    }

    void pushQuiet(int data) {
        Node n = new Node(data);
        n.next = top;
        top = n;
        size++;
    }
}
