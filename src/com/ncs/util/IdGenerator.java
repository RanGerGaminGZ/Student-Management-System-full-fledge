package com.ncs.util;

public class IdGenerator {
    private static int studentIdCounter = 1;
    private static int courseIdCounter = 101; // Starting course IDs from 101
    private static int enrollmentIdCounter = 1001; // Starting enrollment IDs from 1001

    public static int getNextStudentId() {
        return studentIdCounter++;
    }

    public static int getNextCourseId() {
        return courseIdCounter++;
    }

    public static int getNextEnrollmentId() {
        return enrollmentIdCounter++;
    }
}