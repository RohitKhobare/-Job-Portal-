package com.talentbridge;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.talentbridge.entity.Job;
import com.talentbridge.repository.JobRepository;

@SpringBootApplication
public class TalentBridgeApplication {
    public static void main(String[] args) {
        SpringApplication.run(TalentBridgeApplication.class, args);
    }

    @Bean
    public org.springframework.boot.CommandLineRunner dataLoader(JobRepository jobRepository) {
        return args -> {
            if (jobRepository.count() == 0) {
                Job j1 = new Job(null, "Senior Java Developer", "Work on microservices with Spring Boot.", "Java, Spring Boot, SQL", "60k-90k", "Remote", "Full-time", "3+ years",  null, null, null);
                Job j2 = new Job(null, "Frontend Developer (Angular)", "Build responsive UIs with Angular 18.", "Angular, TypeScript, RxJS", "40k-70k", "Remote", "Full-time", "2+ years", null, null, null);
                jobRepository.save(j1);
                jobRepository.save(j2);
            }
        };
    }
}
