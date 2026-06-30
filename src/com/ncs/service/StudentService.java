package com.ncs.service;

import com.ncs.entity.Student;
import com.ncs.repository.StudentRepository;
import com.ncs.exception.EntityNotFoundException;
import com.ncs.util.IdGenerator;
import java.util.List;

public class StudentService {
    private StudentRepository studentRepo;

    // constructor to connect service to the repository

    public StudentService(StudentRepository studentRepo) {
        this.studentRepo = studentRepo;
    }

    // Method to add a student ( mail )
    public void addStudent(String firstName, String lastname, String email, String batch) {
        int newId = IdGenerator.getNextStudentId();
        Student student = new Student(newId, firstName, lastname, email, batch);
        studentRepo.addStudent(student);
        System.out.println("Success! Student added with ID: " + newId);
    }

    // Overloaded method to add a student (without mail)
    public void addStudent(String firstName, String lastName, String batch) {
        int newId = IdGenerator.getNextStudentId();
        Student student = new Student(newId, firstName, lastName, batch);
        studentRepo.addStudent(student);
        System.out.println("Success : ) Student added with ID: " + newId);
    }

    // Total Students
    public List<Student> getAllStudents() {
        return studentRepo.getAllStudents();
    }

    // Find Student by ID
    public Student getStudentById(int id) throws EntityNotFoundException {
        Student student = studentRepo.findById(id);
        if (student == null) {
            throw new EntityNotFoundException("Student with ID" + id + "not found!");
        }
        return student;
    }

    // Deactivate a student instead of deleting them
    public void deactivateStudent(int id) throws EntityNotFoundException {
        Student student = getStudentById(id); // Reusing our method above!
        student.setActive(false);
        System.out.println("Student ID " + id + " has been deactivated.");
    }
}