package com.example.demo.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Student;
import com.example.demo.service.StudentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // Register student
    @PostMapping
    public ResponseEntity<Student> registerStudent(
            @Valid @RequestBody Student student) {

        return ResponseEntity.ok(studentService.registerStudent(student));
    }

    // View all students
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {

        return ResponseEntity.ok(studentService.getAllStudents());
    }

    // Find student by ID
    @GetMapping("/{studentId}")
    public ResponseEntity<Student> getStudentById(
            @PathVariable int studentId) {

        return ResponseEntity.ok(studentService.getStudentById(studentId));
    }

    // Delete registration
    @DeleteMapping("/{studentId}")
    public ResponseEntity<String> deleteStudent(
            @PathVariable int studentId) {

        return ResponseEntity.ok(studentService.deleteStudent(studentId));
    }

    // Custom query - Find by course name
    @GetMapping("/course/{courseName}")
    public ResponseEntity<List<Student>> findByCourseName(
            @PathVariable String courseName) {

        return ResponseEntity.ok(
                studentService.findByCourseName(courseName));
    }

    // Custom query - Find by email
    @GetMapping("/email/{email}")
    public ResponseEntity<Student> findByEmail(
            @PathVariable String email) {

        return ResponseEntity.ok(
                studentService.findByEmail(email));
    }
}