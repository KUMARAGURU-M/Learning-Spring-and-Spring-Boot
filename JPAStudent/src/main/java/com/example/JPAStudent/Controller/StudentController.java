package com.example.JPAStudent.Controller;

import com.example.JPAStudent.Models.Student;
import com.example.JPAStudent.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    public StudentService StudentService;


    @GetMapping("/")
    public String displaymessage(){
        return "Welcome";
    }

    @GetMapping("/student")
    public List<Student> displayStudents(){
        return StudentService.displayStudents();
    }

    @GetMapping("/student/{rno}")
    public Student getStudent(@PathVariable("rno") int rno){
        return StudentService.getStudent(rno);
    }

    @PostMapping("/student")
    public String addStudent(@RequestBody Student student){
        StudentService.addStudent(student);
        return "added";
    }

    @PutMapping("/student")
    public String updateStudent(@RequestBody Student student){
        StudentService.updateStudent(student);
        return "updated";
    }

    @DeleteMapping("/student/{rno}")
    public String deleteStudent(@PathVariable("rno") int rno){
        StudentService.delteStudent(rno);
        return "deleted";
    }

    @DeleteMapping("/student/clear")
    public String deleteAllStudent(){
        StudentService.deleteAllStudent();
        return "deleted all student";
    }

    //declaring custom methods
    @GetMapping("/student/department/{dept}")
    public List<Student> getDetailsByDept(@PathVariable("dept") String dept){
        return StudentService.getDetailsByDept(dept);
    }

    @GetMapping("/student/filter")
    public List<Student> getDetailsByNameAndDept(@Param("name") String name, @Param("dept") String dept){
        return StudentService.getDetailsByNameAndDept(name, dept);
    }

}