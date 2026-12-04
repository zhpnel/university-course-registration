package model;

public abstract class UniversityMember extends Person {
    private String department;

    protected UniversityMember(String id, String fullName, String email, String department) {
        super(id, fullName, email);
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}