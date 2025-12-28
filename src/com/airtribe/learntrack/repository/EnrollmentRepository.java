package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Enrollment;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentRepository {
    private final List<Enrollment> enrollmentDatabase = new ArrayList<>();

    // Save
    public void save(Enrollment enrollment) {
        enrollmentDatabase.add(enrollment);
    }

    // Return
    public List<Enrollment> findAll() {
        return new ArrayList<>(enrollmentDatabase);
    }

    // Optional
    public Enrollment findById(int id) {
        for (Enrollment e : enrollmentDatabase) {
            if (e.getId() == id) {
                return e;
            }
        }
        return null;
    }
}