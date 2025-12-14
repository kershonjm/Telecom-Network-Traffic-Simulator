package simulator;

/**
 * Simple event holder where action is represented by Runnable.
 */
public class Event implements Comparable<Event> {
    private final long timeMs; // event time in milliseconds
    private final EventType type;
    private final Runnable action;
    private final String info; // human info (e.g., "Source 1 ON")

    public Event(long timeMs, EventType type, Runnable action, String info) {
        this.timeMs = timeMs;
        this.type = type;
        this.action = action;
        this.info = info;
    }

    public long getTimeMs() { return timeMs; }
    public EventType getType() { return type; }
    public String getInfo() { return info; }

    public void execute() {
        if (action != null) action.run();
    }

    @Override
    public int compareTo(Event other) {
        return Long.compare(this.timeMs, other.timeMs);
    }

    @Override
    public String toString() {
        return String.format("Event[t=%d,type=%s,info=%s]", timeMs, type, info);
    }
}
