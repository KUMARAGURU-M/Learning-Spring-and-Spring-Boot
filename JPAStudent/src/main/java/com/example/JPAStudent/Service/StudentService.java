package com.example.JPAStudent.Service;

import com.example.JPAStudent.Models.Student;
import com.example.JPAStudent.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    StudentRepository studentRepository;

    public List<Student> displayStudents() {
        return studentRepository.findAll();
    }

    public void addStudent(Student student) {
        studentRepository.save(student);
    }

    public Student getStudent(int rno) {
        return studentRepository.findById(rno).orElse(new Student());
    }


    public void updateStudent(Student student) {
        studentRepository.save(student);
    }

    public void delteStudent(int rno) {
        studentRepository.deleteById(rno);
    }

    public void deleteAllStudent() {
        studentRepository.deleteAll();
    }

    public List<Student> getDetailsByDept(String dept) {
        return studentRepository.findByDept(dept);
    }

    public List<Student> getDetailsByNameAndDept(String name, String dept) {
        return studentRepository.findByNameAndDept(name, dept);
    }
}
