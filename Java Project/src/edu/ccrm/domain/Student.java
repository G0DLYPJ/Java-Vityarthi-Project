package edu.ccrm.domain;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a student, inheriting from the abstract Person class.
 * It encapsulates student-specific information.
 */
public class Student extends Person {

    private final String regNo; // Unique registration number
    private String email;
    private Status status;
    private final List<Enrollment> enrollments;

    /**
     * Enum for student status. An example of a nested type.
     */
    public enum Status {
        ACTIVE,
        INACTIVE,
        GRADUATED
    }

    public Student(int id, Name name, String regNo, String email) {
        super(id, name);
        this.regNo = regNo;
        this.email = email;
        this.status = Status.ACTIVE;
        this.enrollments = new ArrayList<>();
    }

    // Getters
    public String getRegNo() {
        return regNo;
    }

    public String getEmail() {
        return email;
    }

    public Status getStatus() {
        return status;
    }

    public List<Enrollment> getEnrollments() {
        // Defensive copying is not strictly needed if we trust our service layer,
        // but it's good practice for encapsulation.
        return new ArrayList<>(enrollments);
    }
    
    // Setters
    public void setEmail(String email) {
        this.email = email;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    /**
     * Adds an enrollment to the student's record.
     * @param enrollment The enrollment to add.
     */
    public void addEnrollment(Enrollment enrollment) {
        this.enrollments.add(enrollment);
    }
    
    @Override
    public String getDetails() {
        return "Student [ID=" + getId() + ", Name=" + getName() + ", RegNo=" + regNo + ", Status=" + status + "]";
    }

    @Override
    public String toString() {
        return getDetails();
    }
}
