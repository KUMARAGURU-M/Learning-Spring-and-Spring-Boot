package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Car {

//    Field Injection
//    @Autowired
//    public Engine engine;
//
//    public void RunningCar(){
//        engine.start();
//        System.out.println("Car started with engine");
//    }

    //    Constructor Injection
    public Engine engine;

    @Autowired
    public Car(Engine engine) {
        this.engine = engine;
    }


    public void RunningCar(){
        engine.start();
        System.out.println("Car started with engine");
    }

}
