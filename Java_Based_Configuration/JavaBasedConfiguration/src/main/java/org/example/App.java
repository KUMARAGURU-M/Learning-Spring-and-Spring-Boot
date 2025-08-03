package org.example;

import org.example.config.MyConfiguration;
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
        ApplicationContext context = new AnnotationConfigApplicationContext(MyConfiguration.class);
        Student st=(Student) context.getBean("s1");  // Student st= new Student();
//        System.out.println("RollNo : "+ st.getRno());
        st.writeExam();
    }
}
