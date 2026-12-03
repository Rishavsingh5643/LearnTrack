package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import java.util.ArrayList;

public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student addStudent(String firstName, String lastName,
                              String email, String batch) {

        InputValidator.validateNotEmpty(firstName, "First name");
        InputValidator.validateNotEmpty(lastName, "Last name");
        InputValidator.validateEmail(email);
        InputValidator.validateNotEmpty(batch, "Batch");

        int id = IdGenerator.getNextStudentId();

        Student student = new Student(
                id, firstName, lastName, email, batch, true
        );

        studentRepository.save(student);

        return student;
    }

    public Student addStudent(String firstName, String lastName,
                              String batch) {

        return addStudent(firstName, lastName, "", batch);
    }

    public ArrayList<Student> listStudents() {
        return studentRepository.findAll();
    }

    public Student findStudentById(int id) {

        InputValidator.validatePositive(id, "Student ID");

        Student student = studentRepository.findById(id);

        if (student == null) {
            throw new EntityNotFoundException(
                    "Student with ID " + id + " not found"
            );
        }

        return student;
    }

    public void updateStudent(int id, String firstName,
                              String lastName, String email,
                              String batch) {

        Student student = findStudentById(id);

        InputValidator.validateNotEmpty(firstName, "First name");
        InputValidator.validateNotEmpty(lastName, "Last name");
        InputValidator.validateEmail(email);
        InputValidator.validateNotEmpty(batch, "Batch");

        student.setFirstName(firstName);
        student.setLastName(lastName);
        student.setEmail(email);
        student.setBatch(batch);
    }

    public void removeStudent(int id) {

        Student student = findStudentById(id);

        student.setActive(false);
    }
}
