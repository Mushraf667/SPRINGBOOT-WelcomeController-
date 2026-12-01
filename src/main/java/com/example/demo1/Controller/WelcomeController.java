package com.example.demo1.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class WelcomeController {

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Spring Boot Development";
    }

    @GetMapping("/about")
    public String about() {
        return "This is Mushraf currently pursuing my BTech 3rd year";
    }
}