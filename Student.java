public class Student {

    /** Poison pill: compared by identity to tell consumers to stop. */
    public static final Student POISON_PILL = new Student(null, null, null, 0, null);

    private int studentId;
    private String name;
    private String email;
    private String course;
    private double marks;
    private String city;

    public Student(String name, String email, String course, double marks, String city) {
        this.name = name;
        this.email = email;
        this.course = course;
        this.marks = marks;
        this.city = city;
    }

    public Student(int studentId, String name, String email, String course, double marks, String city) {
        this(name, email, course, marks, city);
        this.studentId = studentId;
    }

    public int getStudentId() { return studentId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getCourse() { return course; }
    public double getMarks() { return marks; }
    public String getCity() { return city; }

    @Override
    public String toString() {
        return String.format("ID: %-3d | %-12s | %-24s | %-10s | %6.2f | %s",
                studentId, name, email, course, marks, city);
    }
}
