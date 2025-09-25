package edu.ccrm.domain;

/**
 * Represents an instructor, extending the abstract Person class.
 */
public class Instructor extends Person {
    private String department;

    public Instructor(int id, Name name, String department) {
        super(id, name);
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String getDetails() {
        return "Instructor [ID=" + getId() + ", Name=" + getName() + ", Dept=" + department + "]";
    }
}
