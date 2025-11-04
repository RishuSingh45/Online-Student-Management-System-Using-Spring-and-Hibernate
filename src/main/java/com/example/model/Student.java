package com.example.model;

import jakarta.persistence.*; // [ADD THIS LINE]

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "student_id")
    private int id;

    @Column(name = "name")
    private String name;

    @Column(name = "balance")
    private double balance;

    // This is the link to the Course table
    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;

    // --- Getters, Setters, Constructors ---
    public Student() {}

    public Student(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    // Getters and setters...
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }

    @Override
    public String toString() {
        return "Student{" + "id=" + id + ", name='" + name + '\'' + ", balance=" + balance +
                ", course=" + (course != null ? course.getCourseName() : "None") + '}';
    }
}