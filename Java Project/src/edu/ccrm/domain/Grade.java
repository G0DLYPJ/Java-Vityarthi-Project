package edu.ccrm.domain;

/**
 * Enum representing the grading system.
 * Each grade has an associated grade point value, demonstrating
 * enums with constructors and fields.
 */
public enum Grade {
    S(10.0), // Outstanding
    A(9.0),  // Excellent
    B(8.0),  // Very Good
    C(7.0),  // Good
    D(6.0),  // Average
    F(0.0);  // Fail

    private final double gradePoint;

    /**
     * Constructor for the enum.
     * @param gradePoint The numerical point value for the grade.
     */
    Grade(double gradePoint) {
        this.gradePoint = gradePoint;
    }

    public double getGradePoint() {
        return gradePoint;
    }
}