package com.example.service;

import com.example.dao.StudentDAO;
import com.example.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service // Marks this as a Spring bean for business logic
public class FeeServiceImpl implements FeeService {

    // Inject the DAO (Dependency Injection)
    @Autowired
    private StudentDAO studentDAO;

    @Override
    @Transactional // This annotation wraps the method in a database transaction
    public void addStudent(Student student) {
        studentDAO.saveStudent(student);
    }

    @Override
    @Transactional
    public Student getStudent(int id) {
        return studentDAO.getStudentById(id);
    }

    @Override
    @Transactional
    public List<Student> listStudents() {
        return studentDAO.getAllStudents();
    }

    @Override
    @Transactional // The core requirement!
    public boolean makePayment(int studentId, double amount) {
        // This entire method is "all or nothing"
        // If an exception happens, Spring will automatically ROLLBACK.
        try {
            Student student = studentDAO.getStudentById(studentId);
            if (student == null || student.getBalance() < amount) {
                return false; // Not enough balance
            }
            // 1. Deduct balance
            student.setBalance(student.getBalance() - amount);

            // 2. Update student in DB
            studentDAO.updateStudent(student);

            // (Imagine another operation here, like saving a Payment record)
            // if (true) throw new RuntimeException("Simulating a DB error!"); // Uncomment to test rollback

            return true;
        } catch (Exception e) {
            // Spring's @Transactional will catch this and roll back
            System.out.println("Payment failed! Rolling back... " + e.getMessage());
            return false;
        }
    }

    @Override
    @Transactional
    public boolean issueRefund(int studentId, double amount) {
        Student student = studentDAO.getStudentById(studentId);
        if (student == null || amount <= 0) {
            return false;
        }
        student.setBalance(student.getBalance() + amount);
        studentDAO.updateStudent(student);
        return true;
    }
}