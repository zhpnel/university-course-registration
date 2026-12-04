package model;

public class Student extends UniversityMember {
    private int studyYear;
    private double gpa;
    private int maxCredits;

    public Student(String id, String fullName, String email, String department, int studyYear, double gpa, int maxCredits) {
        super(id, fullName, email, department);
        this.studyYear = studyYear;
        this.gpa = gpa;
        this.maxCredits = maxCredits;
    }

    public int getStudyYear() {
        return studyYear;
    }

    public void setStudyYear(int studyYear) {
        this.studyYear = studyYear;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public int getMaxCredits() {
        return maxCredits;
    }

    public void setMaxCredits(int maxCredits) {
        this.maxCredits = maxCredits;
    }

    @Override
    public String getRoleDescription() {
        return "Student (Year " + studyYear + ", GPA: " + gpa + ", Max credits: " + maxCredits + ")";
    }

    @Override
    public String toString() {
        return getId() + " | " + getFullName() + " | " + getDepartment() + " | " + getRoleDescription();
    }
}