package com.sesame.mscandidature;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients   // active les clients OpenFeign (CandidatClient, JobClient)
public class MsCandidatureApplication {

    public static void main(String[] args) {
        SpringApplication.run(MsCandidatureApplication.class, args);
    }
}
