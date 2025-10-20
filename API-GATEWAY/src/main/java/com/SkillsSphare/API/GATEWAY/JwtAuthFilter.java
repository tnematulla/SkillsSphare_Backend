package com.SkillsSphare.API.GATEWAY;

import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
public class JwtAuthFilter implements GatewayFilter {

    private static final Logger log = LoggerFactory.getLogger(JwtAuthFilter.class);
    private final WebClient webClient;

    public JwtAuthFilter(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.build();
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        String authHeader = exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
        log.info("Auth Header: {}", authHeader);

        if (authHeader == null) {
            log.warn("Missing Authorization header");
            return unauthorized(exchange);
        }

        if (authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7);
            log.info("Validating Bearer token");

            return webClient.get()
                    .uri("http://AUTH-SERVICE/api/v1/auth/validate-token?token=" + token)
                    .retrieve()
                    .bodyToMono(Boolean.class)
                    .flatMap(isValid -> {
                        log.info("Bearer token valid? {}", isValid);
                        if (Boolean.TRUE.equals(isValid)) {
                            return chain.filter(exchange);
                        } else {
                            return unauthorized(exchange);
                        }
                    })
                    .onErrorResume(e -> {
                        log.error("Error validating Bearer token", e);
                        return unauthorized(exchange);
                    });
        }

        if (authHeader.startsWith("Basic ")) {
            String base64Credentials = authHeader.substring("Basic ".length());
            String credentials = new String(Base64.getDecoder().decode(base64Credentials), StandardCharsets.UTF_8);

            String[] values = credentials.split(":", 2);
            if (values.length != 2) {
                log.warn("Invalid Basic Auth format");
                return unauthorized(exchange);
            }
            String username = values[0];
            String password = values[1];

            log.info("Validating Basic Auth for user: {}", username);

            Map<String, String> credsMap = new HashMap<>();
            credsMap.put("username", username);
            credsMap.put("password", password);

            return webClient.post()
                    .uri("http://AUTH-SERVICE/api/v1/auth/validate-basic")
                    .contentType(MediaType.APPLICATION_JSON)
                    .bodyValue(credsMap)
                    .retrieve()
                    .bodyToMono(Boolean.class)
                    .flatMap(isValid -> {
                        log.info("Basic Auth valid? {}", isValid);
                        if (Boolean.TRUE.equals(isValid)) {
                            return chain.filter(exchange);
                        } else {
                            return unauthorized(exchange);
                        }
                    })
                    .onErrorResume(e -> {
                        log.error("Error validating Basic Auth", e);
                        return unauthorized(exchange);
                    });
        }

        log.warn("Unsupported Authorization scheme");
        return unauthorized(exchange);
    }

    private Mono<Void> unauthorized(ServerWebExchange exchange) {
        exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
        return exchange.getResponse().setComplete();
    }
}