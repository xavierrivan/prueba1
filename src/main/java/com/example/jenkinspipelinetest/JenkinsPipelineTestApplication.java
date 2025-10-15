package com.example.jenkinspipelinetest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class JenkinsPipelineTestApplication {

    public static void main(String[] args) {
        SpringApplication.run(JenkinsPipelineTestApplication.class, args);
    }

    @GetMapping("/")
    public String home() {
        return "¡Hola! Esta es una aplicación de prueba para Jenkins Pipeline con Java 17";
    }

    @GetMapping("/health")
    public String health() {
        return "OK - Aplicación funcionando correctamente";
    }

    @GetMapping("/info")
    public String info() {
        return "Jenkins Pipeline Test v1.0.0 - Java 17 - Spring Boot 3.2.0";
    }
}

