// A Stack ADT as an abstract class, built two ways (array and linked nodes); the user code works with both
abstract class IntStack {
    // The ADT: WHAT a stack can do. No word about HOW the numbers are stored
    abstract void push(int value);

    abstract int pop();

    abstract int peek();

    abstract int size();

    boolean isEmpty() { // a normal method built on an abstract one
        return size() == 0;
    }
}

// HOW #1: the numbers sit in an array, and top is the index of the last one
class ArrayStack extends IntStack {
    private int[] items = new int[10];
    private int top = -1;

    void push(int value) {
        top++;
        items[top] = value;
    }

    int pop() {
        int value = items[top];
        top--;
        return value;
    }

    int peek() {
        return items[top];
    }

    int size() {
        return top + 1;
    }
}

// HOW #2: each number sits in its own Node, and each Node points to the one below it
class LinkedStack extends IntStack {
    private static class Node {
        int value;
        Node below;

        Node(int value, Node below) {
            this.value = value;
            this.below = below;
        }
    }

    private Node top = null;
    private int count = 0;

    void push(int value) {
        top = new Node(value, top);
        count++;
    }

    int pop() {
        int value = top.value;
        top = top.below;
        count--;
        return value;
    }

    int peek() {
        return top.value;
    }

    int size() {
        return count;
    }
}

public class StackAdt {
    // The user code only knows the ADT (IntStack), never how it's stored
    static void useStack(IntStack stack) {
        stack.push(10);
        stack.push(20);
        stack.push(30);
        System.out.println("Top: " + stack.peek() + ", size: " + stack.size());
        System.out.println("Popped: " + stack.pop());
        System.out.println("Popped: " + stack.pop());
        System.out.println("Empty? " + stack.isEmpty());
    }

    public static void main(String[] args) {
        System.out.println("-- ArrayStack --");
        useStack(new ArrayStack());
        // Top: 30, size: 3
        // Popped: 30
        // Popped: 20
        // Empty? false

        System.out.println("-- LinkedStack --");
        useStack(new LinkedStack()); // same code, same results
        // Top: 30, size: 3
        // Popped: 30
        // Popped: 20
        // Empty? false
    }
}
