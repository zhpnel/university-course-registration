package model;

import java.time.LocalDate;

public class Enrollment implements Identifiable {
    private final String enrollmentId;
    private final Student student;
    private final Course course;
    private final LocalDate enrolledDate;
    private String status;

    public Enrollment(String enrollmentId, Student student, Course course) {
        this.enrollmentId = enrollmentId;
        this.student = student;
        this.course = course;
        this.enrolledDate = LocalDate.now();
        this.status = "ENROLLED";
    }

    public Enrollment(String enrollmentId, Student student, Course course, LocalDate enrolledDate, String status) {
        this.enrollmentId = enrollmentId;
        this.student = student;
        this.course = course;
        this.enrolledDate = enrolledDate;
        this.status = status;
    }

    @Override
    public String getId() {
        return enrollmentId;
    }

    public String getEnrollmentId() {
        return enrollmentId;
    }

    public Student getStudent() {
        return student;
    }

    public Course getCourse() {
        return course;
    }

    public LocalDate getEnrolledDate() {
        return enrolledDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return enrollmentId + " | Student: " + student.getFullName() + " (" + student.getId() + ")"
                + " | Course: " + course.getCode() + " - " + course.getTitle()
                + " | Date: " + enrolledDate + " | Status: " + status;
    }
}