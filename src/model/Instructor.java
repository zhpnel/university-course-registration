package model;

public class Instructor extends UniversityMember {
    private String academicTitle;

    public Instructor(String id, String fullName, String email, String department, String academicTitle) {
        super(id, fullName, email, department);
        this.academicTitle = academicTitle;
    }

    public String getAcademicTitle() {
        return academicTitle;
    }

    public void setAcademicTitle(String academicTitle) {
        this.academicTitle = academicTitle;
    }

    @Override
    public String getRoleDescription() {
        return academicTitle + " at " + getDepartment();
    }

    @Override
    public String toString() {
        return getId() + " | " + getFullName() + " | " + getRoleDescription();
    }
}
