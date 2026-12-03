package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;
import java.util.ArrayList;

public class EnrollmentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final EnrollmentRepository enrollmentRepository;

    public EnrollmentService(StudentRepository studentRepository,
                             CourseRepository courseRepository,
                             EnrollmentRepository enrollmentRepository) {

        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    public Enrollment enrollStudent(int studentId, int courseId) {

        InputValidator.validatePositive(studentId, "Student ID");
        InputValidator.validatePositive(courseId, "Course ID");

        if (studentRepository.findById(studentId) == null) {
            throw new EntityNotFoundException(
                    "Student with ID " + studentId + " not found"
            );
        }

        if (courseRepository.findById(courseId) == null) {
            throw new EntityNotFoundException(
                    "Course with ID " + courseId + " not found"
            );
        }

        int id = IdGenerator.getNextEnrollmentId();

        Enrollment enrollment = new Enrollment(id, studentId, courseId);

        enrollmentRepository.save(enrollment);

        return enrollment;
    }

    Enrollment findEnrollmentById(int id) {

        InputValidator.validatePositive(id, "Enrollment ID");

        Enrollment enrollment = enrollmentRepository.findById(id);

        if (enrollment == null) {
            throw new EntityNotFoundException(
                    "Enrollment with ID " + id + " not found"
            );
        }

        return enrollment;
    }

    public ArrayList<Enrollment> findEnrollmentsByStudentId(int studentId) {

        InputValidator.validatePositive(studentId, "Student ID");

        if (studentRepository.findById(studentId) == null) {
            throw new EntityNotFoundException(
                    "Student with ID " + studentId + " not found"
            );
        }

        return enrollmentRepository.findByStudentId(studentId);
    }

    public void completeEnrollment(int id) {
        Enrollment enrollment = findEnrollmentById(id);
        enrollment.setStatus(EnrollmentStatus.COMPLETED);
    }

    public void cancelEnrollment(int id) {
        Enrollment enrollment = findEnrollmentById(id);
        enrollment.setStatus(EnrollmentStatus.CANCELLED);
    }
}
