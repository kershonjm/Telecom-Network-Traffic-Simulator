package simulator;

import java.util.PriorityQueue;

/**
 * Thread-unsafe simple wrapper around PriorityQueue for events.
 */
public class EventQueue {
    private final PriorityQueue<Event> pq = new PriorityQueue<>();

    public void add(Event e) {
        pq.add(e);
    }

    public Event poll() {
        return pq.poll();
    }

    public boolean isEmpty() {
        return pq.isEmpty();
    }

    public int size() {
        return pq.size();
    }
}
