package com.example.JenkinDemo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {
        @GetMapping("/hello")
        public String m1(){
            return "hello jenkins";
        }
}
