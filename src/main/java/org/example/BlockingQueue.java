package org.example;

import java.util.LinkedList;

public class BlockingQueue <E> {


    private final LinkedList<E> items = new LinkedList<>();

    private final int capacity;

    public BlockingQueue(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException();
        }
        this.capacity = capacity;
    }

    public synchronized void enqueue(E e) throws InterruptedException {
        while (items.size() == capacity) {
            wait();
        }
        items.add(e);
        notify();
    }

    public synchronized E dequeue() throws InterruptedException {
        while (items.isEmpty()) {
            wait();
        }
        E itre = items.remove();
        notify();
        return itre;
    }

    public synchronized int size() {
        return items.size();
    }
}
