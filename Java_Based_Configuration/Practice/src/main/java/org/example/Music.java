package org.example;


import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
public class Music implements Start{
    public void start(){
        System.out.println("Music is starting");
    }
}