package org.example;


import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Engine implements Start{
    public void start(){
        System.out.println("Engine is Starting");
    }
}
