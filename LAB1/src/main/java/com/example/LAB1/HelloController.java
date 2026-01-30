package com.example.LAB1;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HelloController {
    @RequestMapping("/poly/hello") // [cite: 19]
    public String hello() {
        return "hello"; // [cite: 19]
    }
}