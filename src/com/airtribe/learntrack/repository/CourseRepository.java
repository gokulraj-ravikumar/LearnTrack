package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Course;
import java.util.ArrayList;
import java.util.List;

public class CourseRepository {
    private final List<Course> courseDatabase = new ArrayList<>();

    // Save a new course to the list
    public void save(Course course) {
        courseDatabase.add(course);
    }

    // Return a copy of all courses
    public List<Course> findAll() {
        return new ArrayList<>(courseDatabase);
    }

    // Find a specific course by its unique ID
    public Course findById(int id) {
        for (Course c : courseDatabase) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }
}