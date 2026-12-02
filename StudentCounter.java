/**
 * Shared counter of successful registrations.
 * Thread safety comes from synchronized methods (no AtomicInteger).
 */
public class StudentCounter {

    private int count = 0;

    public synchronized void increment() {
        count++;
    }

    public synchronized int getCount() {
        return count;
    }
}
