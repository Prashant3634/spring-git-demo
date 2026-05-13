package com.example.git_demo_project.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HelloController {

    @GetMapping("/hello")
    public String Hello(){
        return "Hello Prashant Mahajan";
    }

    @GetMapping("/bye")
    public String bye(){
        return "Bye Git!";
    }

}
