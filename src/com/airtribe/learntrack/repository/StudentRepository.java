package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Student;

import java.util.ArrayList;
import java.util.List;

public class StudentRepository {
    private final List<Student> studentDatabase = new ArrayList<>();

    public void save(Student student) {
        studentDatabase.add(student);
    }

    public List<Student> findAll() {
        return new ArrayList<>(studentDatabase);
    }

    public Student findById(int id) {
        for (Student s: studentDatabase) {
            if (s.getId() == id) {
                return s;
            }
        }

        return null;
    }
}
