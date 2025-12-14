package simulator;

import java.util.LinkedList;
import java.util.Queue;

/**
 * Simple FIFO buffer with capacity (in packets).
 */
public class FIFOBuffer {
    private final int capacity;
    private final Queue<Double> queue = new LinkedList<>();
    private int dropped = 0;

    public FIFOBuffer(int capacity) {
        this.capacity = Math.max(0, capacity);
    }

    public synchronized boolean enqueue(double arrivalTime) {
        if (queue.size() >= capacity) {
            dropped++;
            return false;
        }
        queue.add(arrivalTime);
        return true;
    }

    public synchronized Double dequeue() {
        return queue.poll();
    }

    public synchronized int size() {
        return queue.size();
    }

    public synchronized int getDropped() {
        return dropped;
    }

    public int getCapacity() {
        return capacity;
    }

    public synchronized void reset() {
        queue.clear();
        dropped = 0;
    }
}
