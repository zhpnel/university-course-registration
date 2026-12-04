package model;

public class Course implements Identifiable, Enrollable {
    private final String code;
    private String title;
    private int credits;
    private int maxCapacity;
    private int enrolledCount;
    private Instructor instructor;

    public Course(String code, String title, int credits, int maxCapacity, Instructor instructor) {
        this.code = code;
        this.title = title;
        this.credits = credits;
        this.maxCapacity = maxCapacity;
        this.enrolledCount = 0;
        this.instructor = instructor;
    }

    @Override
    public String getId() {
        return code;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public void setMaxCapacity(int maxCapacity) {
        this.maxCapacity = maxCapacity;
    }

    public int getEnrolledCount() {
        return enrolledCount;
    }

    public void setEnrolledCount(int enrolledCount) {
        this.enrolledCount = enrolledCount;
    }

    public Instructor getInstructor() {
        return instructor;
    }

    public void setInstructor(Instructor instructor) {
        this.instructor = instructor;
    }

    @Override
    public boolean hasAvailableSeats() {
        return enrolledCount < maxCapacity;
    }

    @Override
    public int getAvailableSeats() {
        return Math.max(0, maxCapacity - enrolledCount);
    }

    @Override
    public String toString() {
        String instructorName = (instructor != null) ? instructor.getFullName() : "TBA";
        return code + " | " + title + " | Credits: " + credits
                + " | Seats: " + enrolledCount + "/" + maxCapacity
                + " | Instructor: " + instructorName;
    }
}