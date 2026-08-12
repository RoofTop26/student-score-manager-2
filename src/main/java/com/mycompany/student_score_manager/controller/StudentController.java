package com.mycompany.student_score_manager.controller;

import com.mycompany.student_score_manager.model.ScholarshipStudent;
import com.mycompany.student_score_manager.model.Student;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PatchMapping;

@RestController
public class StudentController {

    private static final List<Student> students = new ArrayList<>();
    private static final HashMap<Integer, Student> studentMap = new HashMap<>();

    static {

        Student s1 = new ScholarshipStudent(
                "Nguyen Kim Hieu",
                123456,
                new double[] { 8.25, 10, 9.5, 8, 7.5 },
                5000000);

        Student s2 = new Student(
                "Tran Binh An",
                123457,
                new double[] { 7, 8, 9, 6, 8 });

        Student s3 = new Student(
                "Pham Le Thao Nguyen",
                123458,
                new double[] { 5, 6, 7, 8, 5 });

        Student s4 = new Student(
                "Nguyen Trong Hoang",
                123459,
                new double[] { 4, 5, 6, 4, 5 });

        Student s5 = new ScholarshipStudent(
                "Nguyen Tien Dung",
                123460,
                new double[] { 9, 9, 10, 8, 9 },
                7000000);

        students.add(s1);
        students.add(s2);
        students.add(s3);
        students.add(s4);
        students.add(s5);

        studentMap.put(s1.getStudentId(), s1);
        studentMap.put(s2.getStudentId(), s2);
        studentMap.put(s3.getStudentId(), s3);
        studentMap.put(s4.getStudentId(), s4);
        studentMap.put(s5.getStudentId(), s5);
    }

    @PostMapping("/students")
    public ResponseEntity<Student> addStudent(@RequestBody Student student) {

        students.add(student);
        studentMap.put(student.getStudentId(), student);

        return ResponseEntity.status(201).body(student);
    }

    @GetMapping("/students")
    public ResponseEntity<List<Student>> getStudents() {
        return ResponseEntity.ok(students);
    }

    @GetMapping("/students/{studentId}")
    public ResponseEntity<Student> getStudentById(@PathVariable int studentId) {

        Student student = studentMap.get(studentId);

        if (student == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(student);
    }

    @PutMapping("/students/{studentId}")
    public ResponseEntity<Student> updateStudent(
            @PathVariable int studentId,
            @RequestBody Student updatedStudent) {

        Student student = studentMap.get(studentId);

        if (student == null) {
            return ResponseEntity.notFound().build();
        }

        student.setScores(updatedStudent.getScores());

        studentMap.put(studentId, student);

        return ResponseEntity.ok(student);
    }

    @DeleteMapping("/students/{studentId}")
    public ResponseEntity<Void> deleteStudent(@PathVariable int studentId) {

        Student student = studentMap.get(studentId);

        if (student == null) {
            return ResponseEntity.notFound().build();
        }

        studentMap.remove(studentId);

        students.remove(student);

        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/students/{studentId}")
    public ResponseEntity<Student> patchStudent(
            @PathVariable int studentId,
            @RequestBody Student updatedStudent) {

        Student student = studentMap.get(studentId);

        if (student == null) {
            return ResponseEntity.notFound().build();
        }

        if (updatedStudent.getScores() != null) {
            student.setScores(updatedStudent.getScores());
        }

        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getStudentId() == studentId) {
                students.set(i, student);
                break;
            }
        }

        studentMap.put(studentId, student);

        return ResponseEntity.ok(student);
    }
}