package com.sam.springlessonone;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class SpringLessonOneApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringLessonOneApplication.class, args);
    }

    @GetMapping
    public String helloWorld(){
        return "Helllo World Soring Boot";
    }
}
