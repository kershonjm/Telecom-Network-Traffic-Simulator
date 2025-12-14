import simulator.*;

public class TestEventQueue {

    public static void main(String[] args) {
        System.out.println("Testing EventQueue ordering...");

        EventQueue q = new EventQueue();
        q.add(new Event(2L, EventType.SAMPLE, () -> {}, "a"));
        q.add(new Event(1L, EventType.SAMPLE, () -> {}, "b"));
        q.add(new Event(3L, EventType.SAMPLE, () -> {}, "c"));

        double t1 = q.poll().getTimeMs();
        double t2 = q.poll().getTimeMs();
        double t3 = q.poll().getTimeMs();

        assert Math.abs(t1 - 1.0) < 1e-12 : "Expected 1.0, got " + t1;
        assert Math.abs(t2 - 2.0) < 1e-12 : "Expected 2.0, got " + t2;
        assert Math.abs(t3 - 3.0) < 1e-12 : "Expected 3.0, got " + t3;

        System.out.println("✓ EventQueue ordering test passed!");
    }
}
