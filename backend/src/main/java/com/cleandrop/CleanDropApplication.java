package com.cleandrop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * CleanDropApplication – Entry point for the CleanDrop AI Spring Boot application.
 * Bootstraps the entire application context, auto-configuration, and embedded server.
 */
@SpringBootApplication
public class CleanDropApplication {

    public static void main(String[] args) {
        SpringApplication.run(CleanDropApplication.class, args);
    }
}
