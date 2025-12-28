package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentService {
    private final EnrollmentRepository enrollmentRepository;

    public EnrollmentService(EnrollmentRepository enrollmentRepository) {
        this.enrollmentRepository = enrollmentRepository;
    }

    public void enrollStudent(int studentId, int courseId) {
        Enrollment enrollment = new Enrollment(studentId, courseId, LocalDate.now(), EnrollmentStatus.ACTIVE);
        enrollmentRepository.save(enrollment);
    }

    public List<Enrollment> getEnrollmentsByStudent(int studentId) {
        List<Enrollment> all = enrollmentRepository.findAll();
        List<Enrollment> filtered = new ArrayList<>();
        for (Enrollment e : all) {
            if (e.getStudentId() == studentId) {
                filtered.add(e);
            }
        }
        return filtered;
    }

    public void updateEnrollmentStatus(int id, EnrollmentStatus status) throws EntityNotFoundException {
        Enrollment enrollment = enrollmentRepository.findById(id);
        if (enrollment == null) {
            throw new EntityNotFoundException("Enrollment record " + id + " not found.");
        }
        enrollment.setStatus(status);
    }
}