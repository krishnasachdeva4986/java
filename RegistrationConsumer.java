import java.sql.Connection;
import java.sql.SQLException;
import java.util.concurrent.BlockingQueue;

/** Task 5: takes Students from the queue and inserts them using its own JDBC Connection. */
public class RegistrationConsumer implements Runnable {

    private final String name;
    private final BlockingQueue<Student> queue;
    private final StudentDAO dao;
    private final StudentCounter counter;

    public RegistrationConsumer(String name, BlockingQueue<Student> queue,
                                StudentDAO dao, StudentCounter counter) {
        this.name = name;
        this.queue = queue;
        this.dao = dao;
        this.counter = counter;
    }

    @Override
    public void run() {
        // Each consumer owns one connection for its whole lifetime.
        try (Connection con = DBConnection.getConnection()) {
            while (true) {
                Student s = queue.take();
                if (s == Student.POISON_PILL) {
                    System.out.println(name + ": received poison pill, shutting down");
                    break;
                }
                System.out.println(name + ": Processing " + s.getName());
                try {
                    if (dao.addStudent(con, s)) {
                        counter.increment();
                        System.out.println(name + ": " + s.getName() + " registered successfully");
                    }
                } catch (SQLException e) {
                    System.out.println(name + ": " + s.getName() + " FAILED - " + e.getMessage());
                }
            }
        } catch (SQLException e) {
            System.out.println(name + ": could not obtain connection - " + e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println(name + ": interrupted");
        }
    }
}
