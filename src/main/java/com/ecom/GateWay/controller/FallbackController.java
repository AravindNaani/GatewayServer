package com.ecom.GateWay.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
public class FallbackController {

    @RequestMapping("/contact-support")
    public Mono<String> contactSupport(){
        return  Mono.just("Service not available at the moment, Try again later or please contact support");
    }
}
