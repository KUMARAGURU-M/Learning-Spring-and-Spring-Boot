package com.example.WebPractice.Controller;

import com.example.WebPractice.Service.HelloService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @Autowired
    private HelloService service;


    @GetMapping("/")
    public String Hello(){
        return service.greet();
    }

//    @GetMapping("about")
//    public String About(){
//        return "About us";
//    }
}
