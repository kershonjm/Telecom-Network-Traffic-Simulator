package junit;

import org.junit.Test;
import static org.junit.Assert.*;
import simulator.EventQueue;
import simulator.Event;
import simulator.EventType;

public class TestEventQueueJUnit {

    @Test
    public void testOrderproperty() {
        EventQueue queue = new EventQueue();
        
        Event e1 = new Event(100, EventType.SAMPLE, () -> {}, "t=100");
        Event e2 = new Event(10, EventType.SAMPLE, () -> {}, "t=10");
        Event e3 = new Event(50, EventType.SAMPLE, () -> {}, "t=50");

        queue.add(e1);
        queue.add(e2);
        queue.add(e3);

        assertEquals("Size should be 3", 3, queue.size());

        Event first = queue.poll();
        assertEquals("First event should be t=10", 10, first.getTimeMs());

        Event second = queue.poll();
        assertEquals("Second event should be t=50", 50, second.getTimeMs());

        Event third = queue.poll();
        assertEquals("Third event should be t=100", 100, third.getTimeMs());

        assertTrue("Queue should be empty", queue.isEmpty());
    }
}
