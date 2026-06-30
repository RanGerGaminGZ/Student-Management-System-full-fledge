package com.ncs.repository;

import com.ncs.entity.Course;
import java.util.ArrayList;
import java.util.List;

public class CourseRepository {
    // List to store all courses
    private List<Course> courses;

    public CourseRepository() {
        this.courses = new ArrayList<>();
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public List<Course> getAllCourses() {
        return courses;
    }

    public Course findById(int id) {
        for (Course c : courses) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }
}