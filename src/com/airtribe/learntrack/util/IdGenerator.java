package com.airtribe.learntrack.util;

public class IdGenerator {
    private static int studentIDCounter = 0;
    private static int courseIDCounter = 0;
    private static int enrollmentIDCounter = 0;

    // private constructor to prevent creating objects of this utility class
    private IdGenerator() {}

    public static int generatePersonID() {
        return ++studentIDCounter;
    }

    public static int generateCourseID() {
        return ++courseIDCounter;
    }

    public static int generateEnrollmentID() {
        return ++enrollmentIDCounter;
    }

    public static int getNextStudentId() {
        return studentIDCounter + 1;
    }

    public static int getNextCourseId() {
        return courseIDCounter + 1;
    }

    public static int getNextEnrollmentId() {
        return enrollmentIDCounter + 1;
    }

}
