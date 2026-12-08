package com.sesame.msjob;

import com.sesame.msjob.entity.Job;
import com.sesame.msjob.repository.JobRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableDiscoveryClient
public class MsJobApplication {

    public static void main(String[] args) {
        SpringApplication.run(MsJobApplication.class, args);
    }

    @Bean
    CommandLineRunner init(JobRepository repository) {
        return args -> {
            repository.save(new Job(null, "Developpeur Java", "Informatique", true));
            repository.save(new Job(null, "Comptable", "Finance", false));
            repository.save(new Job(null, "Data Analyst", "Informatique", true));
            System.out.println("Job Data Initialized!");
            repository.findAll().forEach(System.out::println);
        };
    }
}
