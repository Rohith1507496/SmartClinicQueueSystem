// FILE: src/main/java/com/clinic/queue/dsa/ClinicPriorityQueue.java
package com.clinic.queue.dsa;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;

public class ClinicPriorityQueue<T> {

    private final List<T> heap;
    private final Comparator<T> comparator;

    public ClinicPriorityQueue(Comparator<T> comparator) {
        this.heap = new ArrayList<>();
        this.comparator = comparator;
    }

    public int size() {
        return heap.size();
    }

    public boolean isEmpty() {
        return heap.isEmpty();
    }

    public T peek() {
        if (heap.isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }
        return heap.get(0);
    }

    public void insert(T item) {
        heap.add(item);
        siftUp(heap.size() - 1);
    }

    public T extractMin() {
        if (heap.isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }
        T min = heap.get(0);
        T last = heap.remove(heap.size() - 1);
        if (!heap.isEmpty()) {
            heap.set(0, last);
            siftDown(0);
        }
        return min;
    }

    public boolean remove(T item) {
        int index = heap.indexOf(item);
        if (index == -1) {
            return false;
        }
        int lastIndex = heap.size() - 1;
        T last = heap.remove(lastIndex);
        if (index != lastIndex) {
            heap.set(index, last);
            siftDown(index);
            siftUp(index);
        }
        return true;
    }

    public List<T> snapshot() {
        return new ArrayList<>(heap);
    }

    public int positionOf(T item) {
        List<T> sorted = new ArrayList<>(heap);
        sorted.sort(comparator);
        int idx = sorted.indexOf(item);
        return idx == -1 ? -1 : idx + 1;
    }

    private void siftUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;
            if (comparator.compare(heap.get(index), heap.get(parent)) < 0) {
                swap(index, parent);
                index = parent;
            } else {
                break;
            }
        }
    }

    private void siftDown(int index) {
        int size = heap.size();
        while (true) {
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            int smallest = index;

            if (left < size && comparator.compare(heap.get(left), heap.get(smallest)) < 0) {
                smallest = left;
            }
            if (right < size && comparator.compare(heap.get(right), heap.get(smallest)) < 0) {
                smallest = right;
            }
            if (smallest == index) {
                break;
            }
            swap(index, smallest);
            index = smallest;
        }
    }

    private void swap(int i, int j) {
        T tmp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, tmp);
    }
}