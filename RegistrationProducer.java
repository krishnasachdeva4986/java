import java.util.List;
import java.util.concurrent.BlockingQueue;

/** Task 5: creates Student requests and puts them on the queue, then sends one poison pill per consumer. */
public class RegistrationProducer implements Runnable {

    private final BlockingQueue<Student> queue;
    private final List<Student> requests;
    private final int consumerCount;

    public RegistrationProducer(BlockingQueue<Student> queue, List<Student> requests, int consumerCount) {
        this.queue = queue;
        this.requests = requests;
        this.consumerCount = consumerCount;
    }

    @Override
    public void run() {
        try {
            for (Student s : requests) {
                queue.put(s); // blocks when the queue is full
                System.out.println("Producer: Created registration request for " + s.getName());
            }
            for (int i = 0; i < consumerCount; i++) {
                queue.put(Student.POISON_PILL);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Producer: interrupted");
        }
    }
}
