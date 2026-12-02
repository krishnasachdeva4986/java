import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Data access for the students table.
 * Each method takes a Connection so the caller (e.g. each consumer thread)
 * decides which connection to use. All SQL uses PreparedStatement and
 * try-with-resources.
 */
public class StudentDAO {

    private static final String INSERT =
            "INSERT INTO students (name, email, course, marks, city) VALUES (?, ?, ?, ?, ?)";
    private static final String SELECT_ALL = "SELECT * FROM students";
    private static final String SELECT_BY_ID = "SELECT * FROM students WHERE student_id = ?";
    private static final String UPDATE_MARKS = "UPDATE students SET marks = ? WHERE student_id = ?";
    private static final String DELETE = "DELETE FROM students WHERE student_id = ?";
    private static final String SELECT_BY_COURSE = "SELECT * FROM students WHERE course = ?";
    private static final String SELECT_ABOVE = "SELECT * FROM students WHERE marks > ?";
    private static final String SELECT_BELOW = "SELECT * FROM students WHERE marks < ?";
    private static final String AVERAGE = "SELECT AVG(marks) FROM students";

    public boolean addStudent(Connection con, Student s) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement(INSERT)) {
            ps.setString(1, s.getName());
            ps.setString(2, s.getEmail());
            ps.setString(3, s.getCourse());
            ps.setDouble(4, s.getMarks());
            ps.setString(5, s.getCity());
            return ps.executeUpdate() > 0;
        }
    }

    public List<Student> getAllStudents(Connection con) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {
            return readAll(rs);
        }
    }

    public Student getStudentById(Connection con, int id) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement(SELECT_BY_ID)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        }
    }

    public boolean updateMarks(Connection con, int id, double marks) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement(UPDATE_MARKS)) {
            ps.setDouble(1, marks);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean deleteStudent(Connection con, int id) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement(DELETE)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    public List<Student> getStudentsByCourse(Connection con, String course) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement(SELECT_BY_COURSE)) {
            ps.setString(1, course);
            try (ResultSet rs = ps.executeQuery()) {
                return readAll(rs);
            }
        }
    }

    public List<Student> getStudentsAbove(Connection con, double marks) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement(SELECT_ABOVE)) {
            ps.setDouble(1, marks);
            try (ResultSet rs = ps.executeQuery()) {
                return readAll(rs);
            }
        }
    }

    public List<Student> getStudentsBelow(Connection con, double marks) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement(SELECT_BELOW)) {
            ps.setDouble(1, marks);
            try (ResultSet rs = ps.executeQuery()) {
                return readAll(rs);
            }
        }
    }

    public double getAverageMarks(Connection con) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement(AVERAGE);
             ResultSet rs = ps.executeQuery()) {
            return rs.next() ? rs.getDouble(1) : 0.0;
        }
    }

    private List<Student> readAll(ResultSet rs) throws SQLException {
        List<Student> list = new ArrayList<>();
        while (rs.next()) {
            list.add(map(rs));
        }
        return list;
    }

    private Student map(ResultSet rs) throws SQLException {
        return new Student(
                rs.getInt("student_id"),
                rs.getString("name"),
                rs.getString("email"),
                rs.getString("course"),
                rs.getDouble("marks"),
                rs.getString("city"));
    }
}
