import java.sql.Connection;
import java.sql.SQLException;
import java.util.concurrent.Semaphore;

/**
 * Task 1 + 3 + 4: registers one student, updates the shared counter,
 * and limits concurrent DB access with a 3-permit semaphore.
 */
public class StudentRegistrationTask implements Runnable {

    /** At most three threads may run the protected DB operation at once. */
    private static final Semaphore DB_PERMITS = new Semaphore(3);

    private final Student student;
    private final StudentDAO dao;
    private final StudentCounter counter;

    public StudentRegistrationTask(Student student, StudentDAO dao, StudentCounter counter) {
        this.student = student;
        this.dao = dao;
        this.counter = counter;
    }

    @Override
    public void run() {
        String thread = Thread.currentThread().getName();
        try {
            DB_PERMITS.acquire();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println(thread + ": interrupted while waiting for a DB permit for "
                    + student.getName());
            return;
        }
        try {
            System.out.println(thread + ": acquired DB permit, registering " + student.getName());
            try (Connection con = DBConnection.getConnection()) {
                if (dao.addStudent(con, student)) {
                    counter.increment();
                    System.out.println(thread + ": " + student.getName() + " registered successfully");
                } else {
                    System.out.println(thread + ": " + student.getName() + " registration FAILED");
                }
            } catch (SQLException e) {
                System.out.println(thread + ": " + student.getName()
                        + " registration FAILED - " + e.getMessage());
            }
        } finally {
            DB_PERMITS.release();
        }
    }
}
