package edu.ccrm.service;

import edu.ccrm.domain.Course;
import edu.ccrm.domain.Enrollment;
import edu.ccrm.domain.Grade;
import edu.ccrm.domain.Student;

/**
 * Manages the business logic for student enrollments and grading.
 */
public class EnrollmentService {
    private final StudentService studentService;
    private final CourseService courseService;
    private static final int MAX_CREDITS_PER_SEMESTER = 18;


    public EnrollmentService(StudentService studentService, CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
    }

    /**
     * Enrolls a student in a course.
     * @param regNo The registration number of the student.
     * @param courseCode The code of the course.
     * @throws Exception if enrollment is not possible.
     */
    public void enrollStudent(String regNo, String courseCode) throws DuplicateEnrollmentException, MaxCreditLimitExceededException {
        Student student = studentService.findStudentByRegNo(regNo);
        Course course = courseService.findCourseByCode(courseCode);

        if (student == null || course == null) {
            throw new IllegalArgumentException("Student or Course not found.");
        }
        
        // Check for duplicate enrollment
        boolean isAlreadyEnrolled = student.getEnrollments().stream()
            .anyMatch(e -> e.getCourse().getCode().equalsIgnoreCase(courseCode));
            
        if(isAlreadyEnrolled) {
            throw new DuplicateEnrollmentException("Student " + regNo + " is already enrolled in course " + courseCode);
        }

        // Check for credit limit
        int currentCredits = student.getEnrollments().stream()
            .mapToInt(e -> e.getCourse().getCredits())
            .sum();
            
        if (currentCredits + course.getCredits() > MAX_CREDITS_PER_SEMESTER) {
            throw new MaxCreditLimitExceededException("Enrollment would exceed the max credit limit of " + MAX_CREDITS_PER_SEMESTER);
        }
        
        // Assertions for invariants
        assert student.getStatus() == Student.Status.ACTIVE : "Student must be active to enroll.";
        
        Enrollment enrollment = new Enrollment(student, course);
        student.addEnrollment(enrollment);
    }
    
    /**
     * Assigns a grade to a student for a specific course.
     * @param regNo The student's registration number.
     * @param courseCode The course code.
     * @param grade The grade to assign.
     */
    public void assignGrade(String regNo, String courseCode, Grade grade) {
         Student student = studentService.findStudentByRegNo(regNo);
         if (student == null) {
             throw new IllegalArgumentException("Student not found.");
         }
         
         student.getEnrollments().stream()
            .filter(e -> e.getCourse().getCode().equalsIgnoreCase(courseCode))
            .findFirst()
            .ifPresent(enrollment -> enrollment.setGrade(grade));
    }
}
