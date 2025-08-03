package com.example.LearningCRUD.Controller;

import com.example.LearningCRUD.Service.StudentService;
import com.example.LearningCRUD.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    public StudentService studentService;

    @GetMapping("/students")
    public List<Student> showstudent(){
        return studentService.ShowStudents();
    }
}
