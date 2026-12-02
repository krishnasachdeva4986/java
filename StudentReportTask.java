import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

/** Task 2: one report per instance, run concurrently. */
public class StudentReportTask implements Runnable {

    public enum ReportType { ABOVE_75, BELOW_40, AVERAGE }

    private final ReportType type;
    private final StudentDAO dao;

    public StudentReportTask(ReportType type, StudentDAO dao) {
        this.type = type;
        this.dao = dao;
    }

    @Override
    public void run() {
        String thread = Thread.currentThread().getName();
        try (Connection con = DBConnection.getConnection()) {
            switch (type) {
                case ABOVE_75:
                    print(thread, "Students scoring above 75", dao.getStudentsAbove(con, 75));
                    break;
                case BELOW_40:
                    print(thread, "Students scoring below 40", dao.getStudentsBelow(con, 40));
                    break;
                case AVERAGE:
                    System.out.printf("[%s] Average marks: %.2f%n", thread, dao.getAverageMarks(con));
                    break;
            }
        } catch (SQLException e) {
            System.out.println("[" + thread + "] Report " + type + " failed: " + e.getMessage());
        }
    }

    private void print(String thread, String title, List<Student> students) {
        // Build the whole block first so output from different threads is not interleaved.
        StringBuilder sb = new StringBuilder();
        sb.append("[").append(thread).append("] ").append(title).append(":\n");
        if (students.isEmpty()) {
            sb.append("  (none)\n");
        }
        for (Student s : students) {
            sb.append("  ").append(s).append("\n");
        }
        System.out.print(sb);
    }
}
