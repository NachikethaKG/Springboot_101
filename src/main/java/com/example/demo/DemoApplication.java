package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.beans.factory.annotation.Autowired;

@SpringBootApplication
public class DemoApplication implements CommandLineRunner {

    // 1. Create the empty parking space
    private final TaxVerificationService taxService;

    // 2. Spring injects the service into our main app
    @Autowired
    public DemoApplication(TaxVerificationService taxService) {
        this.taxService = taxService;
    }

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    // 3. This runs automatically after Spring finishes starting up
    @Override
    public void run(String... args) throws Exception {
        System.out.println("--- SPRING HAS STARTED ---");
        taxService.verify("TXN-99827-AUDIT");
        System.out.println("--- FINISHED ---");
    }
}