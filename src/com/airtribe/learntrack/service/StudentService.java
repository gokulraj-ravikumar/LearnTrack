package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.StudentRepository;

import java.util.ArrayList;
import java.util.List;

public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // add new student
    public void addStudent(String firstName, String lastName, String email, String batch) {
        Student newStudent = new Student(firstName, lastName, email, batch, true);
        studentRepository.save(newStudent);
    }

    // view all students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // find student by id
    public Student getStudentById(int id) throws EntityNotFoundException{
        Student student = studentRepository.findById(id);

        if (student == null) {
            throw new EntityNotFoundException("Student with ID" + id + " is not found.");
        }

        return student;
    }



    // deactivate student
    public void deactivateStudent(int id) throws EntityNotFoundException{
        Student student = getStudentById(id);

        if (student == null) {
            throw new EntityNotFoundException("Student with ID " + id + " is not found.");
        }

        student.setActive(false);
    }
}
