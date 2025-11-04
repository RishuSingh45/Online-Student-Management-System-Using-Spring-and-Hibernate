package com.example.dao;

import com.example.model.Student;
import java.util.List;

public interface StudentDAO {
    void saveStudent(Student student);
    Student getStudentById(int id);
    void updateStudent(Student student);
    void deleteStudent(int id);
    List<Student> getAllStudents();
}