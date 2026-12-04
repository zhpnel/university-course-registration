package exception;

public class DuplicateEnrollmentException extends RegistrationException {
    public DuplicateEnrollmentException(String studentId, String courseCode) {
        super("Student " + studentId + " is already enrolled in course " + courseCode + ".");
    }
}