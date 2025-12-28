package com.airtribe.learntrack.entity;

import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.util.IdGenerator;
import java.time.LocalDate;

public class Enrollment {
    // Fields: id, studentId, courseId, enrollmentDate, status (e.g., "ACTIVE", "COMPLETED", "CANCELLED" as String or simple enum if you want slightly advanced)

    private final int id;
    private int studentId;
    private int courseId;
    private LocalDate enrollmentDate; // LocalDate.now(); // LocalDate.parse("2025-07-28"); // yyyy-MM-dd
    private EnrollmentStatus status;

    public Enrollment(int studentId, int courseId, LocalDate enrollmentDate, EnrollmentStatus status) {
        this.id = IdGenerator.generateEnrollmentID();
        this.studentId = studentId;
        this.courseId = courseId;
        this.enrollmentDate = enrollmentDate;
        this.status = status;
    }

    @Override
    public String toString() {
        return String.format("Enrollment ID: %-3d | Student ID: %-3d | Course ID: %-3d | Date: %s | Status: %s",
                id, studentId, courseId, enrollmentDate, status);
    }

    // Getters & Setters:

    public int getId() {
        return id;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public LocalDate getEnrollmentDate() {
        return enrollmentDate;
    }

    public void setEnrollmentDate(LocalDate enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }

    public EnrollmentStatus getStatus() {
        return status;
    }

    public void setStatus(EnrollmentStatus status) {
        this.status = status;
    }
}
