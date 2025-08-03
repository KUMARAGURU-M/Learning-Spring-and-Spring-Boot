package org.example;

import Configuration.MyConfiguration;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context= new AnnotationConfigApplicationContext(MyConfiguration.class);
        Car car = context.getBean(Car.class);
        car.setName("Audi");
        System.out.println(car.getName());
        car.startEngine();
    }
}
