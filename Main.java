import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final StudentDAO dao = new StudentDAO();
    private static final RegistrationService service = new RegistrationService();

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in);
             Connection con = DBConnection.getConnection()) {
            boolean running = true;
            while (running) {
                printMenu();
                int choice = readInt(sc, "Enter choice: ");
                try {
                    switch (choice) {
                        case 1: addStudent(sc, con); break;
                        case 2: show(dao.getAllStudents(con)); break;
                        case 3: searchById(sc, con); break;
                        case 4: updateMarks(sc, con); break;
                        case 5: deleteStudent(sc, con); break;
                        case 6: searchByCourse(sc, con); break;
                        case 7: show(dao.getStudentsAbove(con, 75)); break;
                        case 8: service.runConcurrentRegistration(); break;
                        case 9: service.runConcurrentReports(); break;
                        case 10: service.runProducerConsumer(); break;
                        case 0: running = false; break;
                        default: System.out.println("Invalid choice.");
                    }
                } catch (SQLException e) {
                    System.out.println("Database error: " + e.getMessage());
                }
            }
        } catch (SQLException e) {
            System.out.println("Could not connect to database: " + e.getMessage());
        }
        System.out.println("Goodbye!");
    }

    private static void printMenu() {
        System.out.println("\n===== SMART STUDENT MANAGEMENT SYSTEM =====");
        System.out.println("1. Add Student");
        System.out.println("2. Display All Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Update Student Marks");
        System.out.println("5. Delete Student");
        System.out.println("6. Search Students by Course");
        System.out.println("7. Display Students Scoring Above 75");
        System.out.println("--- Multithreading ---");
        System.out.println("8. Concurrent Registration (ExecutorService + Semaphore + Counter)");
        System.out.println("9. Concurrent Reports");
        System.out.println("10. Producer-Consumer Registration");
        System.out.println("0. Exit");
    }

    private static void addStudent(Scanner sc, Connection con) throws SQLException {
        System.out.print("Name: ");
        String name = sc.nextLine().trim();
        System.out.print("Email: ");
        String email = sc.nextLine().trim();
        System.out.print("Course: ");
        String course = sc.nextLine().trim();
        double marks = readDouble(sc, "Marks: ");
        System.out.print("City: ");
        String city = sc.nextLine().trim();
        boolean ok = dao.addStudent(con, new Student(name, email, course, marks, city));
        System.out.println(ok ? "Student added." : "Student not added.");
    }

    private static void searchById(Scanner sc, Connection con) throws SQLException {
        Student s = dao.getStudentById(con, readInt(sc, "Student ID: "));
        System.out.println(s != null ? s : "No student found.");
    }

    private static void updateMarks(Scanner sc, Connection con) throws SQLException {
        int id = readInt(sc, "Student ID: ");
        double marks = readDouble(sc, "New marks: ");
        System.out.println(dao.updateMarks(con, id, marks) ? "Marks updated." : "No student found.");
    }

    private static void deleteStudent(Scanner sc, Connection con) throws SQLException {
        int id = readInt(sc, "Student ID: ");
        System.out.println(dao.deleteStudent(con, id) ? "Student deleted." : "No student found.");
    }

    private static void searchByCourse(Scanner sc, Connection con) throws SQLException {
        System.out.print("Course: ");
        show(dao.getStudentsByCourse(con, sc.nextLine().trim()));
    }

    private static void show(List<Student> list) {
        if (list.isEmpty()) {
            System.out.println("No records found.");
            return;
        }
        list.forEach(System.out::println);
    }

    private static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    private static double readDouble(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
