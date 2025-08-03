package org.example;

public class Pen implements Writer{

    public Pen(){
        System.out.println("Pen constructor");
    }

    public void write(){
        System.out.println("Pen is writing");
    }
}
