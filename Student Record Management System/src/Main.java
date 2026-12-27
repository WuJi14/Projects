import exception.InvalidDataException;
import exception.StudentNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;
import model.Student;
import service.FileService;
import service.StudentService;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static StudentService service = new StudentService();
    static FileService fileService = new FileService();

    public static void main(String[] args) {

        int choice = -1;

        do {
            System.out.println("\n===== STUDENT RECORD MANAGEMENT =====");
            System.out.println("1. Load students from file");
            System.out.println("2. Add new student");
            System.out.println("3. Remove student");
            System.out.println("4. Search student");
            System.out.println("5. Show all students");
            System.out.println("6. Stream Reports");
            System.out.println("7. Save to file");
            System.out.println("0. Exit");

            System.out.print("Enter choice: ");
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
                continue;
            }

            try {
                switch (choice) {

                    case 1:
                        loadStudents();
                        break;

                    case 2:
                        addStudent();
                        break;

                    case 3:
                        removeStudent();
                        break;

                    case 4:
                        searchStudent();
                        break;

                    case 5:
                        service.displayAllStudents();
                        break;

                    case 6:
                        showReports();
                        break;

                    case 7:
                        saveStudents();
                        break;

                    case 0:
                        System.out.println("Goodbye!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (InvalidDataException | StudentNotFoundException e) {
                System.out.println("Error: " + e.getMessage());

            } catch (IOException e) {
                System.out.println("File Error: " + e.getMessage());
            }

        } while (choice != 0);

        sc.close();
    }

    public static void loadStudents() throws IOException {
        List<Student> students = fileService.loadStudents();
        service.setStudents(students);
    }

    public static void addStudent() throws InvalidDataException {

        System.out.print("Enter ID: ");
        String id = sc.nextLine().trim();

        System.out.print("Enter Name: ");
        String name = sc.nextLine().trim();

        int age;
        double marks;
        try {
            System.out.print("Enter Age: ");
            age = Integer.parseInt(sc.nextLine().trim());

            System.out.print("Enter Marks: ");
            marks = Double.parseDouble(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            throw new InvalidDataException("Age and marks must be valid numbers!");
        }

        if (id.isEmpty() || name.isEmpty()) {
            throw new InvalidDataException("ID and name cannot be empty!");
        }

        if (age <= 0 || marks < 0 || marks > 100) {
            throw new InvalidDataException("Invalid age or marks!");
        }

        Student student = new Student(id, name, age, marks);
        service.addStudent(student);
    }

    public static void removeStudent() throws StudentNotFoundException {

        System.out.print("Enter student ID: ");
        String id = sc.nextLine().trim();

        service.removeStudent(id);
    }

    public static void searchStudent() throws StudentNotFoundException {

        System.out.print("Enter student ID: ");
        String id = sc.nextLine().trim();

        Student student = service.searchStudent(id);

        System.out.println("\nStudent Found:");
        student.displayInfo();
    }

    public static void showReports() {

        System.out.println("\n===== STREAM REPORTS =====");

        service.showTopStudent();
        service.showHighMarks();
        service.sortByMarks();
        service.showAverageMarks();
        service.groupByGrade();
        service.countByGrade();
    }

    public static void saveStudents() throws IOException {
        fileService.saveStudents(service.getStudents());
    }
}