package com.SkillsSphare.API.GATEWAY;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    @Bean
    public RouteLocator gatewayRoutes(RouteLocatorBuilder builder, JwtAuthFilter jwtAuthFilter) {
        return builder.routes()

                // Auth Service — no JWT check
                .route("auth-service", r -> r
                        .path("/api/v1/auth/**")
                        .uri("lb://AUTH-SERVICE"))

                // User Service — JWT required
                .route("user-service", r -> r
                        .path("/api/v1/users/**")
                        .filters(f -> f.filter(jwtAuthFilter))
                        .uri("lb://USER-SERVICE"))

                // Project Service — JWT required
                .route("project-service", r -> r
                        .path("/api/v1/projects/**")
                        .filters(f -> f.filter(jwtAuthFilter))
                        .uri("lb://PROJECT-SERVICE"))

                // Bid Service — JWT required
                .route("bid-service", r -> r
                        .path("/api/v1/bids/**")
                        .filters(f -> f.filter(jwtAuthFilter))
                        .uri("lb://BID-SERVICE"))
                //Payment Service - JWT required
                .route("payment-service", r -> r
                        .path("/api/v1/payments/**")
                        .filters(f -> f.filter(jwtAuthFilter))
                        .uri("lb://PAYMENT-SERVICE"))
                .route("contract-service", r -> r
                        .path("/api/v1/contracts/**")
                        .filters(f -> f.filter(jwtAuthFilter))
                        .uri("lb://CONTRACT-SERVICE"))

                .build();
    }
}

