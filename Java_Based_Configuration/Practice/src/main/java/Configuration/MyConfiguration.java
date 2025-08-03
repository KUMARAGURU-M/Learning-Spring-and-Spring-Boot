package Configuration;

import org.example.Car;
import org.example.Engine;
import org.example.Music;
import org.example.Start;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
@ComponentScan("org.example")
public class MyConfiguration {

}