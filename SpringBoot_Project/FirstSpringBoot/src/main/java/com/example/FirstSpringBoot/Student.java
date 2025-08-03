package com.example.FirstSpringBoot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component //managed bean

public class Student {
    int age;


    // field injection
//    @Autowired
//    private Pen pen;


    //Setter Injection
//    private Pen pen;
//
//    @Autowired
//    public void setPen(Pen pen) {
//        this.pen = pen;
//    }


    //constructor Injection
    private Pen pen;

    @Autowired
    public Student(Pen pen) {
        this.pen = pen;
    }

    public void show(){
        System.out.println("I am in student");
    }
    public void writing(){
        pen.write();
    }
}
