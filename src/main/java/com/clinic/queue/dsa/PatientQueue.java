// FILE: src/main/java/com/clinic/queue/dsa/PatientQueue.java
package com.clinic.queue.dsa;

import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;

public class PatientQueue<T> {

    private QueueNode<T> head;
    private QueueNode<T> tail;
    private int size;

    private final Map<T, QueueNode<T>> index = new HashMap<>();

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void enqueue(T item) {
        QueueNode<T> node = new QueueNode<>(item);
        if (tail == null) {
            head = tail = node;
        } else {
            tail.next = node;
            node.prev = tail;
            tail = node;
        }
        index.put(item, node);
        size++;
    }

    public T dequeue() {
        if (head == null) {
            throw new NoSuchElementException("Queue is empty");
        }
        QueueNode<T> node = head;
        head = head.next;
        if (head != null) {
            head.prev = null;
        } else {
            tail = null;
        }
        index.remove(node.data);
        size--;
        return node.data;
    }

    public T peekFront() {
        if (head == null) {
            throw new NoSuchElementException("Queue is empty");
        }
        return head.data;
    }

    public boolean contains(T item) {
        return index.containsKey(item);
    }

    public boolean remove(T item) {
        QueueNode<T> node = index.get(item);
        if (node == null) {
            return false;
        }
        if (node.prev != null) {
            node.prev.next = node.next;
        } else {
            head = node.next;
        }
        if (node.next != null) {
            node.next.prev = node.prev;
        } else {
            tail = node.prev;
        }
        index.remove(item);
        size--;
        return true;
    }

    public int positionOf(T item) {
        if (!index.containsKey(item)) {
            return -1;
        }
        int pos = 1;
        QueueNode<T> curr = head;
        while (curr != null) {
            if (curr.data.equals(item)) {
                return pos;
            }
            curr = curr.next;
            pos++;
        }
        return -1;
    }
}