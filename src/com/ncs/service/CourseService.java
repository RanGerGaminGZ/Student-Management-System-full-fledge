package com.ncs.service;

import com.ncs.entity.Course;
import com.ncs.repository.CourseRepository;
import com.ncs.exception.EntityNotFoundException;
import com.ncs.util.IdGenerator;

import java.util.List;

public class CourseService {
    private CourseRepository courseRepo;

    public CourseService(CourseRepository courseRepo) {
        this.courseRepo = courseRepo;
    }

    // New Course
    public void addCourse(String courseName, String description, int durationInWeeks) {
        int newId = IdGenerator.getNextCourseId();
        // C capital kar diya hai
        Course course = new Course(newId, courseName, description, durationInWeeks);
        courseRepo.addCourse(course);
        System.out.println("Success: Course added with ID: " + newId);
    }

    // View all courses
    public List<Course> getAllCourses() {
        return courseRepo.getAllCourses();
    }

    // To Find a course or error
    public Course getCourseById(int id) throws EntityNotFoundException {
        Course course = courseRepo.findById(id);
        // 'courses' ko 'course' kar diya hai
        if (course == null) {
            throw new EntityNotFoundException("Course with ID " + id + " not found!");
        }
        return course;
    }

    // Course activation
    public void setCourseStatus(int id, boolean isActive) throws EntityNotFoundException {
        Course course = getCourseById(id);
        course.setActive(isActive);
        String statusText = isActive ? "Activated" : "Deactivated";
        System.out.println("Course ID " + id + " has been " + statusText);
    }
}