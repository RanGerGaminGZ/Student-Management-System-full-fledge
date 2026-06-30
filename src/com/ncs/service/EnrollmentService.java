package com.ncs.service;

import com.ncs.entity.Enrollment;
import com.ncs.repository.EnrollmentRepository;
import com.ncs.enums.EnrollmentStatus;
import com.ncs.exception.EntityNotFoundException;
import com.ncs.util.IdGenerator;
import java.util.List;

public class EnrollmentService {
    private EnrollmentRepository enrollmentRepo;

    public EnrollmentService(EnrollmentRepository enrollmentRepo) {
        this.enrollmentRepo = enrollmentRepo;
    }

    // Enroll a student in a course
    public void enrollStudent(int studentId, int courseId, String date) {
        int newId = IdGenerator.getNextEnrollmentId();
        Enrollment enrollment = new Enrollment(newId, studentId, courseId, date);
        enrollmentRepo.addEnrollment(enrollment);
        System.out.println("Success! Student ID " + studentId + " enrolled in Course ID " + courseId + " (Enrollment ID: " + newId + ")");
    }

    // View enrollments for a specific student
    public List<Enrollment> getEnrollmentsForStudent(int studentId) {
        return enrollmentRepo.getEnrollmentsByStudentId(studentId);
    }

    // Mark enrollment as completed or cancelled
    public void updateEnrollmentStatus(int enrollmentId, EnrollmentStatus newStatus) throws EntityNotFoundException {
        List<Enrollment> allEnrollments = enrollmentRepo.getAllEnrollments();

        // Loop through all enrollments to find the matching ID
        for (Enrollment e : allEnrollments) {
            if (e.getId() == enrollmentId) {
                e.setStatus(newStatus);
                System.out.println("Enrollment ID " + enrollmentId + " status updated to: " + newStatus);
                return; // Stop the method once we find it
            }
        }

        // If the loop finishes and nothing was returned, the ID doesn't exist
        throw new EntityNotFoundException("Enrollment with ID " + enrollmentId + " not found!");
    }
}