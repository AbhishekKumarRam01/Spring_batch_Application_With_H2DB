package com.abhi.it.controller;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CustomerRestController {
    
    @Autowired
    private Job job;
    
    @Autowired
    private JobLauncher jobLauncher;
    
    @GetMapping("/import-customers")
    public String loadCsvToDb() {
        try {
            JobParameters jobParameters = new JobParametersBuilder()
                    .addLong("Start-At", System.currentTimeMillis())
                    .toJobParameters();
            
            jobLauncher.run(job, jobParameters);
            return "✅ Batch job started successfully! Check console for details.";
            
        } catch (Exception e) {
            e.printStackTrace();
            return "❌ Error starting batch job: " + e.getMessage();
        }
    }
    
    @GetMapping("/")
    public String home() {
        return "Spring Boot Batch with H2 is running!<br>" +
               "Use <a href='/import-customers'>/import-customers</a> to start batch job<br>" +
               "Use <a href='/h2-console'>/h2-console</a> to view database";
    }
}