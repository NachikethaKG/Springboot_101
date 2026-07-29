package com.example.demo;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

@Service
public class TaxVerificationService {
    
    private final ReportGenerator reportGenerator;

    @Autowired 
    public TaxVerificationService(ReportGenerator reportGenerator) {
        this.reportGenerator = reportGenerator;
    }

    public void verify(String transaction) {
        System.out.println("Verifying transaction: " + transaction);
        reportGenerator.generate(transaction);
    }
}