import java.util.ArrayList;
import java.util.Scanner;

// Student Class – holds student information
class Student {
    private final int id;
    private String name;
    private int age;
    private String course;

    public Student(int id, String name, int age, String course) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getCourse() { return course; }

    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setCourse(String course) { this.course = course; }

    @Override
    public String toString() {
        return String.format("%-5d %-20s %-5d %-15s", id, name, age, course);
    }
}

// Student Management System Class
class StudentManagementSystem {
    private final ArrayList<Student> students = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);

    // Add Student
    public void addStudent() {
        System.out.print("Enter Student ID: ");
        int id = getValidInt();

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Age: ");
        int age = getValidInt();

        System.out.print("Enter Course: ");
        String course = scanner.nextLine();

        students.add(new Student(id, name, age, course));
        System.out.println("Student added successfully!");
    }

    // View All Students
    public void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }

        System.out.println("\n-------------------------------------------------------");
        System.out.printf("%-5s %-20s %-5s %-15s%n", "ID", "Name", "Age", "Course");
        System.out.println("-------------------------------------------------------");

        for (Student s : students) {
            System.out.println(s);
        }
        System.out.println("-------------------------------------------------------");
    }

    // Update Student
    public void updateStudent() {
        System.out.print("Enter Student ID to Update: ");
        int id = getValidInt();

        Student student = findStudent(id);
        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        System.out.print("Enter New Name: ");
        student.setName(scanner.nextLine());

        System.out.print("Enter New Age: ");
        student.setAge(getValidInt());

        System.out.print("Enter New Course: ");
        student.setCourse(scanner.nextLine());

        System.out.println("Student updated successfully!");
    }

    // Delete Student
    public void deleteStudent() {
        System.out.print("Enter Student ID to Delete: ");
        int id = getValidInt();

        Student student = findStudent(id);
        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        students.remove(student);
        System.out.println("Student deleted successfully!");
    }

    // Find student by ID
    private Student findStudent(int id) {
        for (Student s : students) {
            if (s.getId() == id)
                return s;
        }
        return null;
    }

    // Menu
    public void start() {
        while (true) {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = getValidInt();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewStudents();
                case 3 -> updateStudent();
                case 4 -> deleteStudent();
                case 5 -> {
                    System.out.println("Exiting... Thank you!");
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    // Input validation – ensures integers only
    private int getValidInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Invalid input! Enter a number: ");
            }
        }
    }
}

// Main Class
public class StudentManagementApp {
    public static void main(String[] args) {
        StudentManagementSystem sms = new StudentManagementSystem();
        sms.start();
    }
}

