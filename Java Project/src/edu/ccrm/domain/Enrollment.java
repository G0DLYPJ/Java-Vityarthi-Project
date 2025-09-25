package edu.ccrm.domain;

import java.time.LocalDate;

/**
 * Represents the enrollment of a student in a specific course.
 * It links a Student to a Course and stores the grade obtained.
 */
public class Enrollment {
    private Student student;
    private Course course;
    private Grade grade;
    private final LocalDate enrollmentDate;

    public Enrollment(Student student, Course course) {
        this.student = student;
        this.course = course;
        this.enrollmentDate = LocalDate.now();
    }

    // Getters and Setters
    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public Grade getGrade() {
        return grade;
    }

    public void setGrade(Grade grade) {
        this.grade = grade;
    }

    public LocalDate getEnrollmentDate() {
        return enrollmentDate;
    }
    
    @Override
    public String toString() {
        return "Enrollment{" +
                "student=" + student.getRegNo() +
                ", course=" + course.getCode() +
                ", grade=" + (grade != null ? grade : "Not Graded") +
                ", enrollmentDate=" + enrollmentDate +
                '}';
    }
}
