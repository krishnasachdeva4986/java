import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/** Orchestrates the multithreading tasks (Module 2). */
public class RegistrationService {

    private final StudentDAO dao = new StudentDAO();
    private final StudentCounter counter = new StudentCounter();

    /** Suffix keeps emails unique across repeated runs (email is UNIQUE). */
    private final String runId = Long.toString(System.currentTimeMillis() % 100000);

    private Student newStudent(String name, String course, double marks, String city) {
        String email = name.toLowerCase() + runId + "@college.edu";
        return new Student(name, email, course, marks, city);
    }

    /** Tasks 1, 3, 4: five concurrent registrations using a thread pool. */
    public void runConcurrentRegistration() {
        List<Student> students = List.of(
                newStudent("Amit", "CSE", 82, "Delhi"),
                newStudent("Sneha", "ECE", 67, "Mumbai"),
                newStudent("Karan", "CSE", 35, "Pune"),
                newStudent("Divya", "IT", 91, "Chennai"),
                newStudent("Vikram", "ME", 58, "Jaipur"));

        ExecutorService pool = Executors.newFixedThreadPool(5);
        try {
            for (Student s : students) {
                pool.execute(new StudentRegistrationTask(s, dao, counter));
            }
        } finally {
            shutdownAndWait(pool);
        }
        System.out.println("Total successfully registered (shared counter): " + counter.getCount());
    }

    /** Task 2: three reports in parallel. */
    public void runConcurrentReports() {
        ExecutorService pool = Executors.newFixedThreadPool(3);
        try {
            pool.execute(new StudentReportTask(StudentReportTask.ReportType.ABOVE_75, dao));
            pool.execute(new StudentReportTask(StudentReportTask.ReportType.BELOW_40, dao));
            pool.execute(new StudentReportTask(StudentReportTask.ReportType.AVERAGE, dao));
        } finally {
            shutdownAndWait(pool);
        }
    }

    /** Task 5: one producer, two consumers, ArrayBlockingQueue(5), poison pills. */
    public void runProducerConsumer() {
        final int consumers = 2;
        BlockingQueue<Student> queue = new ArrayBlockingQueue<>(5);

        List<Student> requests = new ArrayList<>();
        requests.add(newStudent("Rahul", "CSE", 78, "Delhi"));
        requests.add(newStudent("Priya", "IT", 88, "Pune"));
        requests.add(newStudent("Arjun", "ECE", 45, "Kolkata"));
        requests.add(newStudent("Neha", "CSE", 72, "Bhopal"));
        requests.add(newStudent("Rohan", "ME", 39, "Lucknow"));
        requests.add(newStudent("Anita", "IT", 95, "Surat"));
        requests.add(newStudent("Sahil", "ECE", 61, "Nagpur"));

        Thread producer = new Thread(new RegistrationProducer(queue, requests, consumers), "Producer");
        Thread c1 = new Thread(new RegistrationConsumer("Consumer-1", queue, dao, counter), "Consumer-1");
        Thread c2 = new Thread(new RegistrationConsumer("Consumer-2", queue, dao, counter), "Consumer-2");

        producer.start();
        c1.start();
        c2.start();

        try {
            producer.join();
            c1.join();
            c2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("All registration requests processed!");
        System.out.println("Total successfully registered (shared counter): " + counter.getCount());
    }

    private void shutdownAndWait(ExecutorService pool) {
        pool.shutdown();
        try {
            if (!pool.awaitTermination(60, TimeUnit.SECONDS)) {
                pool.shutdownNow();
            }
        } catch (InterruptedException e) {
            pool.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}
