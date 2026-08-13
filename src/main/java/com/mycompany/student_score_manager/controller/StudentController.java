package com.mycompany.student_score_manager.controller;

import com.mycompany.student_score_manager.model.Student;
import com.mycompany.student_score_manager.repository.StudentRepository;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    private final StudentRepository studentRepository;

    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @PostMapping("/students")
    public ResponseEntity<Student> addStudent(@RequestBody Student student) {

        studentRepository.save(student);

        return ResponseEntity.status(201).body(student);
    }

    @GetMapping("/students")
    public ResponseEntity<List<Student>> getStudents() {

        return ResponseEntity.ok(studentRepository.findAll());
    }

    @GetMapping("/students/{studentId}")
    public ResponseEntity<Student> getStudentById(
            @PathVariable int studentId) {

        return studentRepository.findById(studentId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/students/{studentId}")
    public ResponseEntity<Student> updateStudent(
            @PathVariable int studentId,
            @RequestBody Student updatedStudent) {

        Student student = studentRepository.findById(studentId)
                .orElse(null);

        if (student == null) {
            return ResponseEntity.notFound().build();
        }

        student.setScores(updatedStudent.getScores());

        studentRepository.save(student);

        return ResponseEntity.ok(student);
    }

    @DeleteMapping("/students/{studentId}")
    public ResponseEntity<Void> deleteStudent(
            @PathVariable int studentId) {

        if (!studentRepository.existsById(studentId)) {
            return ResponseEntity.notFound().build();
        }

        studentRepository.deleteById(studentId);

        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/students/{studentId}")
    public ResponseEntity<Student> patchStudent(
            @PathVariable int studentId,
            @RequestBody Student updatedStudent) {

        Student student = studentRepository.findById(studentId)
                .orElse(null);

        if (student == null) {
            return ResponseEntity.notFound().build();
        }

        if (updatedStudent.getScores() != null) {
            student.setScores(updatedStudent.getScores());
        }

        studentRepository.save(student);

        return ResponseEntity.ok(student);
    }
}