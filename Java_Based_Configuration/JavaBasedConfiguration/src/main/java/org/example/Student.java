package org.example;

public class Student {

    private int rno;
    private Writer writer;

    public int getRno() {
        return rno;
    }

    public void setRno(int rno) {
        this.rno = rno;
    }

    public Writer getWriter() {
        return writer;
    }

    public void setWriter(Writer writer) {
        this.writer = writer;
    }

    public void writeExam(){
        writer.write();
    }

    public Student() {
        System.out.println("Student Constructor");
    }
    public void show(){
        System.out.println("Student show method");
    }
}
