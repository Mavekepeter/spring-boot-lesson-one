package com.sam.springlessonone;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/v1/software-enginneers")
public class SoftwareEngineerController {

    @GetMapping
    public List<SoftwareEngineer>getEngineers(){
        return List.of(
                new SoftwareEngineer(
                        1,
                        "james",
                        "js,node,react,tailwindcss"

                ),
                new SoftwareEngineer(
                        2,
                        "Jamila",
                        "Java,spring,SpringBoot,Python"

                )
        );
    }
}
