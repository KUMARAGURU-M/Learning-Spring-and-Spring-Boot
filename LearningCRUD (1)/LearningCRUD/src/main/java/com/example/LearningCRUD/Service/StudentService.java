package com.example.LearningCRUD.Service;

import com.example.LearningCRUD.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {
    private List<Student> students = new ArrayList<>(List.of(
            new Student(10, "Alice", "AI"),
            new Student(20, "John", "IT")
    ));

    public List<Student> ShowStudents() {
        return students;
    }

    public Student getStudentDetails(int rollno) {
        int index=0;
        for(int i=0;i<students.size();i++){
            if(students.get(i).getRno()==rollno){
                index=i;
            }
        }
        return students.get(index);
    }

    public void addstudent(Student student) {
        students.add(student);
    }

    public void updatestudent(Student student) {
        int index=0;
        for(int i=0;i<students.size();i++){
            if(students.get(i).getRno()==student.getRno()){
                index=i;
                break;
            }
        }
        students.set(index,student);
    }

    public String deleteStudent(int rollno) {
        int index=0;
        boolean found=false;
        for(int i=0;i<students.size();i++){
            if(students.get(i).getRno()==rollno){
                index=i;
                found=true;
                break;
            }
        }
        if(found){
            students.remove(index);
            return "deleted";
        }
        return "no such student exist";
    }
}