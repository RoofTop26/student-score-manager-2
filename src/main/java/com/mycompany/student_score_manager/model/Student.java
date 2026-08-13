/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.student_score_manager.model;

import java.util.Arrays;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;

/**
 *
 * @author DELL
 */
@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "student_type")
public class Student {

    private String name;
    @Id
    private int studentId;
    private double[] scores;

    public Student() {
    }

    public Student(String name, int studentId, double[] scores) {
        this.name = name;
        this.studentId = studentId;
        this.scores = scores.clone();
    }

    public Student(String name, int studentId) {
        this(name, studentId, new double[5]);
    }

    public String getName() {
        return name;
    }

    public int getStudentId() {
        return studentId;
    }

    public double[] getScores() {
        return scores.clone();
    }

    public double getAverage() {

        double tong = 0;

        for (double diem : scores) {
            tong += diem;
        }

        return tong / scores.length;
    }

    public boolean isPassed() {
        return getAverage() >= 5.0;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public void setScores(double[] scores) {
        this.scores = scores.clone();
    }

    @Override
    public String toString() {
        return "Ten: " + name
                + "\nMa SV: " + studentId
                + "\nDiem: " + Arrays.toString(scores)
                + "\nKet qua: " + (isPassed() ? "Dat" : "Khong dat");
    }
}
