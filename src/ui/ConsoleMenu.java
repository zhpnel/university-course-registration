package ui;

import exception.CourseFullException;
import exception.DuplicateEnrollmentException;
import exception.EntityNotFoundException;
import model.Course;
import model.Enrollment;
import model.Instructor;
import model.Student;
import service.RegistrationService;

import java.util.List;
import java.util.Scanner;

public class ConsoleMenu {
    private final RegistrationService registrationService;
    private final Scanner scanner;

    public ConsoleMenu(RegistrationService registrationService) {
        this.registrationService = registrationService;
        this.scanner = new Scanner(System.in);
    }

    public void seedSampleData() {
        Instructor profIvanov = new Instructor(
                "INS-1", "Alexey Smirnov", "a.smirnov@university.edu",
                "Computer Science", "Associate Professor"
        );
        Instructor drKim = new Instructor(
                "INS-2", "Elena Kim", "e.kim@university.edu",
                "Network Security", "Senior Lecturer"
        );

        registrationService.addCourse(new Course("CS101", "Object-Oriented Programming", 5, 2, profIvanov));
        registrationService.addCourse(new Course("SEC202", "Network Security Fundamentals", 6, 3, drKim));
        registrationService.addCourse(new Course("DB150", "Database Systems", 4, 2, profIvanov));

        registrationService.registerStudent(new Student(
                "STU-101", "Zhanelya Orazbekova", "z.orazbekova@university.edu",
                "Network Security", 2, 3.85, 18
        ));
        registrationService.registerStudent(new Student(
                "STU-102", "Aizada Serikova", "a.serikova@university.edu",
                "Network Security", 2, 3.70, 18
        ));
        registrationService.registerStudent(new Student(
                "STU-103", "Maral Sain", "m.sain@university.edu",
                "Computer Science", 2, 3.90, 18
        ));
    }

    public void start() {
        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> printStudents();
                case "2" -> printCourses();
                case "3" -> handleEnrollment();
                case "4" -> printEnrollments();
                case "5" -> handleStudentEnrollments();
                case "0" -> {
                    running = false;
                    System.out.println("Exiting University Course Registration System. Goodbye!");
                }
                default -> System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n=== UNIVERSITY COURSE REGISTRATION ===");
        System.out.println("1. List all students");
        System.out.println("2. List all courses");
        System.out.println("3. Enroll student in a course");
        System.out.println("4. View all enrollments");
        System.out.println("5. View enrollments by student ID");
        System.out.println("0. Exit");
        System.out.print("Choose an option: ");
    }

    private void printStudents() {
        List<Student> students = registrationService.getAllStudents();
        System.out.println("\n--- Students ---");
        students.forEach(s -> System.out.println(s.toString()));
    }

    private void printCourses() {
        List<Course> courses = registrationService.getAllCourses();
        System.out.println("\n--- Courses ---");
        courses.forEach(c -> System.out.println(c.toString()));
    }

    private void handleEnrollment() {
        System.out.print("Enter Student ID (e.g., STU-101): ");
        String studentId = scanner.nextLine().trim();
        System.out.print("Enter Course Code (e.g., CS101): ");
        String courseCode = scanner.nextLine().trim();

        try {
            Enrollment enrollment = registrationService.enrollStudent(studentId, courseCode);
            System.out.println("Enrollment successful: " + enrollment);
        } catch (EntityNotFoundException | DuplicateEnrollmentException | CourseFullException | IllegalStateException e) {
            System.out.println("Enrollment failed: " + e.getMessage());
        }
    }

    private void printEnrollments() {
        List<Enrollment> enrollments = registrationService.getAllEnrollments();
        System.out.println("\n--- All Enrollments ---");
        if (enrollments.
                isEmpty()) {
            System.out.println("No enrollments yet.");
            return;
        }
        enrollments.forEach(e -> System.out.println(e.toString()));
    }

    private void handleStudentEnrollments() {
        System.out.print("Enter Student ID: ");
        String studentId = scanner.nextLine().trim();
        List<Enrollment> enrollments = registrationService.getEnrollmentsByStudent(studentId);
        System.out.println("\n--- Enrollments for " + studentId + " ---");
        if (enrollments.isEmpty()) {
            System.out.println("No enrollments found for this student.");
            return;
        }
        enrollments.forEach(e -> System.out.println(e.toString()));
    }
}