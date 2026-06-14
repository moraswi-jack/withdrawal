package com.enviro.assessment.junior.thabiso;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class WithdrawalSystemApplication {
    public static void main(String[] args) {
        SpringApplication.run(WithdrawalSystemApplication.class, args);
        System.out.println("========================================");
        System.out.println("Enviro365 Withdrawal System Started!");
        System.out.println("========================================");
        System.out.println("API URL: http://localhost:8080/api");
        System.out.println("H2 Console: http://localhost:8080/h2-console");
        System.out.println("========================================");
    }
}