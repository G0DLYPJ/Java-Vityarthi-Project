package edu.ccrm.service;

import edu.ccrm.domain.Enrollment;
import edu.ccrm.domain.Grade;
import edu.ccrm.domain.Student;

import java.text.DecimalFormat;
import java.util.List;

/**
 * Service responsible for generating student transcripts and calculating GPA.
 */
public class TranscriptService {

    private static final DecimalFormat df = new DecimalFormat("0.00");

    /**
     * Generates a formatted transcript for a given student.
     * @param student The student for whom to generate the transcript.
     * @return A string representation of the transcript.
     */
    public String generateTranscript(Student student) {
        StringBuilder sb = new StringBuilder();
        sb.append("----------------------------------------\n");
        sb.append("           ACADEMIC TRANSCRIPT          \n");
        sb.append("----------------------------------------\n");
        sb.append("Student Name: ").append(student.getName()).append("\n");
        sb.append("Reg No:       ").append(student.getRegNo()).append("\n");
        sb.append("Status:       ").append(student.getStatus()).append("\n");
        sb.append("----------------------------------------\n");
        sb.append(String.format("%-10s %-30s %-8s %-5s\n", "Code", "Course Title", "Credits", "Grade"));
        sb.append("----------------------------------------\n");

        List<Enrollment> enrollments = student.getEnrollments();
        if (enrollments.isEmpty()) {
            sb.append("No courses enrolled.\n");
        } else {
            for (Enrollment e : enrollments) {
                sb.append(String.format("%-10s %-30s %-8d %-5s\n",
                        e.getCourse().getCode(),
                        e.getCourse().getTitle(),
                        e.getCourse().getCredits(),
                        e.getGrade() != null ? e.getGrade().name() : "N/A"));
            }
        }

        sb.append("----------------------------------------\n");
        sb.append("GPA: ").append(df.format(calculateGPA(student))).append("\n");
        sb.append("----------------------------------------\n");

        return sb.toString();
    }

    /**
     * Calculates the Grade Point Average (GPA) for a student.
     * @param student The student whose GPA is to be calculated.
     * @return The calculated GPA.
     */
    public double calculateGPA(Student student) {
        List<Enrollment> gradedEnrollments = student.getEnrollments().stream()
                .filter(e -> e.getGrade() != null)
                .collect(java.util.stream.Collectors.toList());

        if (gradedEnrollments.isEmpty()) {
            return 0.0;
        }

        double totalPoints = 0;
        int totalCredits = 0;

        for (Enrollment e : gradedEnrollments) {
            totalPoints += e.getGrade().getGradePoint() * e.getCourse().getCredits();
            totalCredits += e.getCourse().getCredits();
        }

        return totalCredits == 0 ? 0.0 : totalPoints / totalCredits;
    }
}
