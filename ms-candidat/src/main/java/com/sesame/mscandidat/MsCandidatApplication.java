package com.sesame.mscandidat;

import com.sesame.mscandidat.entity.Candidat;
import com.sesame.mscandidat.repository.CandidatRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableDiscoveryClient
public class MsCandidatApplication {

    public static void main(String[] args) {
        SpringApplication.run(MsCandidatApplication.class, args);
    }

    // Donnees de test inserees au demarrage dans la base H2
    @Bean
    CommandLineRunner init(CandidatRepository repository) {
        return args -> {
            repository.save(new Candidat(null, "Ben Salem", "Hadir", "hadir@mail.tn", "11223344"));
            repository.save(new Candidat(null, "Trabelsi", "Sami", "sami@mail.tn", "55667788"));
            repository.save(new Candidat(null, "Gharbi", "Mariem", "mariem@mail.tn", "99887766"));
            System.out.println("Candidat Data Initialized!");
            repository.findAll().forEach(System.out::println);
        };
    }
}
