package dsa;

import model.Student;
import java.util.Arrays;
import java.util.NoSuchElementException;

public class MaxHeap {
    private Student[] heap;
    private int size;

    public MaxHeap(int initialCapacity) {
        if (initialCapacity <= 0) {
            throw new IllegalArgumentException("Initial capacity must be > 0.");
        }
        this.heap = new Student[initialCapacity];
        this.size = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public void insert(Student s) {
        if (s == null) {
            throw new IllegalArgumentException("Student cannot be null.");
        }
        if (size == heap.length) {
            heap = Arrays.copyOf(heap, heap.length * 2);
        }
        heap[size] = s;
        heapifyUp(size);
        size++;
    }

    public Student peekMax() {
        if (isEmpty()) {
            throw new NoSuchElementException("Heap is empty.");
        }
        return heap[0];
    }

    public Student extractMax() {
        if (isEmpty()) {
            throw new NoSuchElementException("Heap is empty.");
        }
        Student max = heap[0];
        heap[0] = heap[--size];
        heap[size] = null;
        if (size > 0) {
            heapifyDown(0);
        }
        return max;
    }

    private void heapifyUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;
            if (heap[index].compareTo(heap[parent]) < 0) {
                swap(index, parent);
                index = parent;
            } else {
                break;
            }
        }
    }

    private void heapifyDown(int index) {
        while (true) {
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            int best = index;

            if (left < size && heap[left].compareTo(heap[best]) < 0) {
                best = left;
            }
            if (right < size && heap[right].compareTo(heap[best]) < 0) {
                best = right;
            }
            if (best == index) {
                break;
            }
            swap(index, best);
            index = best;
        }
    }

    private void swap(int i, int j) {
        Student tmp = heap[i];
        heap[i] = heap[j];
        heap[j] = tmp;
    }
}