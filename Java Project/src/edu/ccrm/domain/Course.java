package edu.ccrm.domain;

/**
 * Represents a course offered by the institution.
 * This class uses the Builder pattern for object creation to handle
 * multiple constructor parameters gracefully.
 */
public class Course {

    private final String code; // e.g., CS101
    private final String title; // e.g., Introduction to Computer Science
    private final int credits;
    private Instructor instructor;
    private final Semester semester;
    private final String department;

    // Private constructor to be used by the Builder
    private Course(CourseBuilder builder) {
        this.code = builder.code;
        this.title = builder.title;
        this.credits = builder.credits;
        this.instructor = builder.instructor;
        this.semester = builder.semester;
        this.department = builder.department;
    }

    // Getters
    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getCredits() {
        return credits;
    }

    public Instructor getInstructor() {
        return instructor;
    }

    public Semester getSemester() {
        return semester;
    }

    public String getDepartment() {
        return department;
    }

    // Setter for instructor as it can be assigned later
    public void setInstructor(Instructor instructor) {
        this.instructor = instructor;
    }
    
    @Override
    public String toString() {
        return "Course{" +
                "code='" + code + '\'' +
                ", title='" + title + '\'' +
                ", credits=" + credits +
                ", instructor=" + (instructor != null ? instructor.getName() : "TBD") +
                ", semester=" + semester +
                ", department='" + department + '\'' +
                '}';
    }

    // --- Builder Pattern Implementation ---
    /**
     * The static nested Builder class for creating Course instances.
     */
    public static class CourseBuilder {
        private final String code;
        private final String title;
        private int credits;
        private Instructor instructor;
        private Semester semester;
        private String department;

        public CourseBuilder(String code, String title) {
            this.code = code;
            this.title = title;
        }

        public CourseBuilder credits(int credits) {
            this.credits = credits;
            return this;
        }

        public CourseBuilder instructor(Instructor instructor) {
            this.instructor = instructor;
            return this;
        }

        public CourseBuilder semester(Semester semester) {
            this.semester = semester;
            return this;
        }

        public CourseBuilder department(String department) {
            this.department = department;
            return this;
        }

        public Course build() {
            // Can add validation here before creating the object
            return new Course(this);
        }
    }
}