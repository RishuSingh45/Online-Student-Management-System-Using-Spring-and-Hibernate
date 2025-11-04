package com.example.main;

import com.example.config.AppConfig;
import com.example.model.Student;
import com.example.service.FeeService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {
        // 1. Load the Spring Configuration
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        // 2. Get the Service bean from Spring context
        FeeService feeService = context.getBean(FeeService.class);

        System.out.println("--- Student Management System Loaded ---");

        // --- Example Usage ---

        // Create a student
        Student tempStudent = new Student("John Doe", 500.00);
        feeService.addStudent(tempStudent);
        System.out.println("Added student: " + tempStudent);

        // List all students
        System.out.println("\nAll Students:");
        feeService.listStudents().forEach(System.out::println);

        // Make a payment
        System.out.println("\nMaking payment for student ID 1...");
        boolean success = feeService.makePayment(1, 200.00);
        if (success) {
            System.out.println("Payment successful!");
        } else {
            System.out.println("Payment failed.");
        }

        // Check student balance
        System.out.println("Updated student record:");
        System.out.println(feeService.getStudent(1));

        // (You can build a full Scanner-based menu here)

        // 4. Close the context
        context.close();
    }
}