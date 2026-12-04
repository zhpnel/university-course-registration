package service;

import exception.CourseFullException;
import exception.DuplicateEnrollmentException;
import exception.EntityNotFoundException;
import model.Course;
import model.Enrollment;
import model.Student;
import repository.CourseRepository;
import repository.EnrollmentRepository;
import repository.StudentRepository;

import java.util.List;
import java.util.UUID;

public class RegistrationService {
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final EnrollmentRepository enrollmentRepository;

    public RegistrationService(
            StudentRepository studentRepository,
            CourseRepository courseRepository,
            EnrollmentRepository enrollmentRepository
    ) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    public void registerStudent(Student student) {
        studentRepository.save(student);
    }

    public void addCourse(Course course) {
        courseRepository.save(course);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public List<Enrollment> getAllEnrollments() {
        return enrollmentRepository.findAll();
    }

    public List<Enrollment> getEnrollmentsByStudent(String studentId) {
        return enrollmentRepository.findByStudentId(studentId);
    }

    public Enrollment enrollStudent(String studentId, String courseCode)
            throws EntityNotFoundException, DuplicateEnrollmentException, CourseFullException {

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new EntityNotFoundException("Student", studentId));

        Course course = courseRepository.findById(courseCode)
                .orElseThrow(() -> new EntityNotFoundException("Course", courseCode));

        boolean alreadyEnrolled = enrollmentRepository.findByStudentId(studentId).stream()
                .anyMatch(e -> e.getCourse().getCode().equals(courseCode) && "ENROLLED".equals(e.getStatus()));

        if (alreadyEnrolled) {
            throw new DuplicateEnrollmentException(studentId, courseCode);
        }

        if (!course.hasAvailableSeats()) {
            throw new CourseFullException(courseCode);
        }

        int currentCredits = enrollmentRepository.findByStudentId(studentId).stream()
                .filter(e -> "ENROLLED".equals(e.getStatus()))
                .mapToInt(e -> e.getCourse().getCredits())
                .sum();

        if (currentCredits + course.getCredits() > student.getMaxCredits()) {
            throw new IllegalStateException(
                    "Credit limit exceeded for student " + studentId
                            + " (" + currentCredits + "/" + student.getMaxCredits() + ")"
            );
        }

        String enrollmentId = "ENR-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        Enrollment enrollment = new Enrollment(enrollmentId, student, course);
        enrollmentRepository.save(enrollment);

        course.setEnrolledCount(course.getEnrolledCount() + 1);
        courseRepository.save(course);

        return enrollment;
    }
}
