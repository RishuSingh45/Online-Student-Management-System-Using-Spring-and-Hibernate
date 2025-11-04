package com.example.service;

import com.example.model.Student;
import java.util.List;

public interface FeeService {
    void addStudent(Student student);
    Student getStudent(int id);
    List<Student> listStudents();

    // Transactional methods
    boolean makePayment(int studentId, double amount);
    boolean issueRefund(int studentId, double amount);
}