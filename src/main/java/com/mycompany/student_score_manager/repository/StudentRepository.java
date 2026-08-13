package com.mycompany.student_score_manager.repository;

import com.mycompany.student_score_manager.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Integer> {
}