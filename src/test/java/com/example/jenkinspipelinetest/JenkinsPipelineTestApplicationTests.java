package com.example.jenkinspipelinetest;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

@SpringBootTest
@TestPropertySource(properties = {
    "spring.main.web-application-type=none"
})
class JenkinsPipelineTestApplicationTests {

    @Test
    void contextLoads() {
        // Esta prueba verifica que el contexto de Spring se carga correctamente
    }

    @Test
    void applicationStarts() {
        // Prueba básica para verificar que la aplicación puede iniciarse
        assert true;
    }
}

