package com.example.LearningCRUD.Controller;

import com.example.LearningCRUD.Service.StudentService;
import com.example.LearningCRUD.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    private StudentService studentService;


    @GetMapping("/")
    public String show(){
        return "show page";
    }

    @GetMapping("/student")
    public List<Student> showstudent() {
        return studentService.ShowStudents();
    }

    @GetMapping("/student/{rno}")
    public Student getDetailsStudent(@PathVariable("rno") int rollno){
        return studentService.getStudentDetails(rollno);
    }

    @PostMapping("student")
    public String adding(@RequestBody Student student){
        studentService.addstudent(student);
        return "student added";
    }

    @PutMapping("student")
    public String update(@RequestBody Student student){
        studentService.updatestudent(student);
        return "student updated";
    }

    @DeleteMapping("/student/{rno}")
    public String deleteStudent(@PathVariable("rno") int rollno){
        return studentService.deleteStudent(rollno);
    }
}
