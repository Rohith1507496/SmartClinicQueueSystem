// FILE: src/main/java/com/clinic/queue/dsa/QueueNode.java
package com.clinic.queue.dsa;

class QueueNode<T> {
    T data;
    QueueNode<T> prev;
    QueueNode<T> next;

    QueueNode(T data) {
        this.data = data;
    }
}