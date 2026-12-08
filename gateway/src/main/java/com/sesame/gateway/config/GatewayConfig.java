package com.sesame.gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

/**
 * Dynamic Routing en configuration Java (meme chose que gateway.properties).
 * path() = Predicate, stripPrefix() = Filter, uri() = destination (lb:// = via Eureka).
 *
 * Active seulement avec le profil "java" pour ne pas doubler les routes :
 * Program arguments : --spring.profiles.active=java
 * (et mettre locator.enabled=false + supprimer les routes de gateway.properties)
 */
@Configuration
@Profile("java")
public class GatewayConfig {

    @Bean
    public RouteLocator gatewayRoutes(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("ms-candidat", r -> r.path("/api/candidats/**")
                        .filters(f -> f.stripPrefix(1))
                        .uri("lb://MS-CANDIDAT"))
                .route("ms-job", r -> r.path("/api/jobs/**")
                        .filters(f -> f.stripPrefix(1))
                        .uri("lb://MS-JOB"))
                .route("ms-candidature", r -> r.path("/api/candidatures/**")
                        .filters(f -> f.stripPrefix(1))
                        .uri("lb://MS-CANDIDATURE"))
                // Static Routing : adresse fixe, sans Eureka
                .route("candidat-statique", r -> r.path("/statique/**")
                        .filters(f -> f.stripPrefix(1))
                        .uri("http://localhost:8081"))
                .build();
    }
}
