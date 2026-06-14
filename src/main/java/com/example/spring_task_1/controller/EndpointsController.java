package com.example.spring_task_1.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@RestController
public class EndpointsController {
    @GetMapping()
    public String getreGretings() {
        return "Добро пожаловать в мой первый Spring Boot API!";
    }

    @GetMapping("/info")
    public String getInfo() {
        StringBuilder sb = new StringBuilder();
        sb.append("Spring, ");
        sb.append("1.0.0, ");
        sb.append("Igor, ");
        return sb.toString();
    }

    @GetMapping("/greet/{name}")
    public String getreNameGretings(@PathVariable String name) {
        return "Добро пожаловать," + name;
    }

    @GetMapping("/time")
    public String getTime() {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("MM-dd-yy HH:mm:ss");
        String text = dtf.format( LocalDateTime.now() );
        return text;
    }
}
