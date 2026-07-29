package com.example.demo;

import org.springframework.stereotype.Component;

@Component
public class PdfReportGenerator implements ReportGenerator {
    @Override
    public void generate(String data) {
        System.out.println("Generating PDF report for: " + data);
    }
}
