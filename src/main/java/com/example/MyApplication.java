package com.example;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController //Stereotype Annotation which hints that the following class has a special role: our class is a Web @Controller: So Spring considers it when handling incoming web requests.

@SpringBootApplication
public class MyApplication {
    @RequestMapping("/") //this annotation provides "routing" information. It tells Spring that any HTTP request with the / path should be mapped to the home method.
    String home() {
        return "Hello World!!!";
    }

    public static void main(String[] args) {
        SpringApplication.run(MyApplication.class, args);
    }
}