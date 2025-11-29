package com.example.Hello.service;

import org.springframework.stereotype.Service;

@Service
public class HelloService {

    public String getWelcomeMessage(String name) {
        return "Hello, " + name + " Welcome to Spring Boot";
    }
}
