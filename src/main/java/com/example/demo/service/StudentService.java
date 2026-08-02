package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.exception.StudentNotFoundException;
import com.example.demo.model.Student;

@Service
public class StudentService {

    private final List<Student> students = new ArrayList<>();

    // Register student
    public Student registerStudent(Student student) {
        students.add(student);
        return student;
    }

    // View all students
    public List<Student> getAllStudents() {
        return students;
    }

    // Find student by ID
    public Student getStudentById(int studentId) {

        return students.stream()
                .filter(student -> student.getStudentId() == studentId)
                .findFirst()
                .orElseThrow(() ->
                        new StudentNotFoundException(
                                "Student with ID " + studentId + " not found"));
    }

    // Delete registration
    public String deleteStudent(int studentId) {

        Student student = getStudentById(studentId);

        students.remove(student);

        return "Student registration deleted successfully";
    }

    // Custom Query 1 - Find students by course name
    public List<Student> findByCourseName(String courseName) {

        return students.stream()
                .filter(student ->
                        student.getCourseName().equalsIgnoreCase(courseName))
                .toList();
    }

    // Custom Query 2 - Find students by email
    public Student findByEmail(String email) {

        return students.stream()
                .filter(student ->
                        student.getEmail().equalsIgnoreCase(email))
                .findFirst()
                .orElseThrow(() ->
                        new StudentNotFoundException(
                                "Student with email " + email + " not found"));
    }
}