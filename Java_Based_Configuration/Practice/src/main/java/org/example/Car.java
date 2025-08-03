package org.example;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Car {
    private String name;
//
//    @Autowired
//    @Qualifier("music")
    private Start start;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Start getStart() {
        return start;
    }

    public void setStart(Start start) {
        this.start = start;
    }

    public Car(){
        System.out.println("In CAR constructor");
    }

    public void startEngine(){
        start.start();
    }
@Autowired
    public Car(Start start) {
        this.start = start;
    }
}
