package com.ecom.GateWay;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.time.LocalDateTime;

@SpringBootApplication
@EnableFeignClients
public class GateWayServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(GateWayServerApplication.class, args);
    }

    @Bean
    public RouteLocator routeLocator(RouteLocatorBuilder routeLocatorBuilder) {
        return routeLocatorBuilder.routes()
                .route(r -> r
                        .path("/ecom/securityservice/**")
                        .filters(f -> f
                                .rewritePath("/ecom/securityservice/(?<remaining>.*)", "/${remaining}")
                                .addResponseHeader("X-Response-Time", LocalDateTime.now().toString())
                                .circuitBreaker(c -> c.setName("SecurityServiceCircuitBreaker")
                                        .setFallbackUri("forward:/contact-support"))
                        )
                        .uri("lb://SECURITYSERVICE")
                )
                .route(r -> r
                        .path("/ecom/notificationservice/**")
                        .filters(f -> f
                                .rewritePath("/ecom/notificationservice/(?<remaining>.*)", "/${remaining}")
                                .addResponseHeader("X-Response-Time", LocalDateTime.now().toString())
                        )
                        .uri("lb://NOTIFICATIONSERVICE")
                )
                .build();
    }

}
