package dsa;

import java.util.NoSuchElementException;

public class ArrayStack<T> {
    private final T[] data;
    private final int capacity;
    private int top;

    @SuppressWarnings("unchecked")
    public ArrayStack(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("InvalidCapacity: capacity must be > 0.");
        }
        this.capacity = capacity;
        this.data = (T[]) new Object[capacity];
        this.top = -1;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == capacity - 1;
    }

    public int size() {
        return top + 1;
    }

    public void push(T item) {
        if (isFull()) {
            throw new IllegalStateException("StackOverflow: stack is full.");
        }
        data[++top] = item;
    }

    public T pop() {
        if (isEmpty()) {
            throw new NoSuchElementException("StackUnderflow: stack is empty.");
        }
        T item = data[top];
        data[top--] = null;
        return item;
    }

    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("StackUnderflow: stack is empty.");
        }
        return data[top];
    }
}