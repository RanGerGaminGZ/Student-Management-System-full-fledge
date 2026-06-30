package com.ncs.repository;

import com.ncs.entity.Student;
import java.util.ArrayList;
import java.util.List;

public class StudentRepository {
    // List to store all students
    private List<Student> students;

    public StudentRepository() {
        this.students = new ArrayList<>();
    }

    // Method to save a student
    public void addStudent(Student student) {
        students.add(student);
    }

    // Method to get the whole list
    public List<Student> getAllStudents() {
        return students;
    }

    // Method to search a student by their ID
    public Student findById(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null; // Return null if not found
    }
}