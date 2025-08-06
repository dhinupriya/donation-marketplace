package com.donationmarketplace.apigateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {
    
    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                // User Service Routes
                .route("user-service", r -> r
                        .path("/api/users/**")
                        .filters(f -> f
                                .rewritePath("/api/users/(?<segment>.*)", "/api/users/${segment}")
                                .addRequestHeader("X-Response-Time", System.currentTimeMillis() + ""))
                        .uri("lb://user-service"))
                
                // Item Service Routes
                .route("item-service", r -> r
                        .path("/api/items/**")
                        .filters(f -> f
                                .rewritePath("/api/items/(?<segment>.*)", "/api/items/${segment}")
                                .addRequestHeader("X-Response-Time", System.currentTimeMillis() + ""))
                        .uri("lb://item-service"))
                
                // Donor Service Routes
                .route("donor-service", r -> r
                        .path("/api/donations/**")
                        .filters(f -> f
                                .rewritePath("/api/donations/(?<segment>.*)", "/api/donations/${segment}")
                                .addRequestHeader("X-Response-Time", System.currentTimeMillis() + ""))
                        .uri("lb://donor-service"))
                
                // Receiver Service Routes
                .route("receiver-service", r -> r
                        .path("/api/pickup-requests/**")
                        .filters(f -> f
                                .rewritePath("/api/pickup-requests/(?<segment>.*)", "/api/pickup-requests/${segment}")
                                .addRequestHeader("X-Response-Time", System.currentTimeMillis() + ""))
                        .uri("lb://receiver-service"))
                
                // Swagger UI Routes
                .route("user-service-swagger", r -> r
                        .path("/user-service/**")
                        .filters(f -> f
                                .rewritePath("/user-service/(?<segment>.*)", "/${segment}"))
                        .uri("lb://user-service"))
                
                .route("item-service-swagger", r -> r
                        .path("/item-service/**")
                        .filters(f -> f
                                .rewritePath("/item-service/(?<segment>.*)", "/${segment}"))
                        .uri("lb://item-service"))
                
                .route("donor-service-swagger", r -> r
                        .path("/donor-service/**")
                        .filters(f -> f
                                .rewritePath("/donor-service/(?<segment>.*)", "/${segment}"))
                        .uri("lb://donor-service"))
                
                .route("receiver-service-swagger", r -> r
                        .path("/receiver-service/**")
                        .filters(f -> f
                                .rewritePath("/receiver-service/(?<segment>.*)", "/${segment}"))
                        .uri("lb://receiver-service"))
                
                .build();
    }
} 