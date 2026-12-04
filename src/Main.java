import repository.CourseRepository;
import repository.EnrollmentRepository;
import repository.StudentRepository;
import service.RegistrationService;
import ui.ConsoleMenu;

public class Main {
    public static void main(String[] args) {
        StudentRepository studentRepository = new StudentRepository();
        CourseRepository courseRepository = new CourseRepository();
        EnrollmentRepository enrollmentRepository = new EnrollmentRepository();

        RegistrationService registrationService = new RegistrationService(
                studentRepository,
                courseRepository,
                enrollmentRepository
        );

        ConsoleMenu menu = new ConsoleMenu(registrationService);
        menu.seedSampleData();
        menu.start();
    }
}