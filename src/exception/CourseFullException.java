package exception;

public class CourseFullException extends RegistrationException {
    public CourseFullException(String courseCode) {
        super("Course " + courseCode + " has no available seats.");
    }
}