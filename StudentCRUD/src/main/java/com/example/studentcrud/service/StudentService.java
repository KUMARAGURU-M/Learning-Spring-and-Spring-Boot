package com.example.studentcrud.service;

import com.example.studentcrud.Student;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class StudentService {
    private List<Student> students = Arrays.asList(
            new Student(10, "Alice", "AI"),
            new Student(20, "John", "IT")
    );

    public List<Student> ShowStudents() {
        return students;
    }
}
