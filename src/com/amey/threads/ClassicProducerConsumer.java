package com.amey.threads;

import java.util.LinkedList;
import java.util.Queue;


public class ClassicProducerConsumer {
    public static void main(String[] args) {
        CustomBuffer buffer = new CustomBuffer(3); // Shared buffer

        // Producer Thread
        Thread producer = new Thread(() -> {
            int value = 0;
            try {
                while (true) {
                    buffer.produce(value++);
                    Thread.sleep(500);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        // Consumer Thread
        Thread consumer = new Thread(() -> {
            try {
                while (true) {
                    buffer.consume();
                    Thread.sleep(10000);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        producer.start();
        consumer.start();
    }
}

class CustomBuffer {
    private final Queue<Integer> queue = new LinkedList<>();
    private final int capacity;

    public CustomBuffer(int capacity) {
        this.capacity = capacity;
    }

    // Producer method
    public synchronized void produce(int value) throws InterruptedException {
        // Use a 'while' loop to guard against spurious wakeups
        while (queue.size() == capacity) {
            wait(); // Buffer full, producer waits and releases lock
        }

        queue.add(value);
        System.out.println("Produced: " + value);

        // Notify the consumer thread that an item is available
        notifyAll();
    }

    // Consumer method
    public synchronized int consume() throws InterruptedException {
        // Use a 'while' loop to guard against spurious wakeups
        while (queue.isEmpty()) {
            wait(); // Buffer empty, consumer waits and releases lock
        }

        int value = queue.poll();
        System.out.println("Consumed: " + value);

        // Notify the producer thread that space has opened up
        notifyAll();
        return value;
    }
}