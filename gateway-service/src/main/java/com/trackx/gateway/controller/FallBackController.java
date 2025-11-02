package com.trackx.gateway.controller;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

public class FallBackController {

    @GetMapping("/authFallback")
    public String fallback1(){
        return "Service is not available";
    }

    @GetMapping("/authFallback")
    public String fallback2(){
        return "Service is not available";
    }

    @GetMapping("/tFallback")
    public String fallback3(){
        return "Service is not available";
    }

    @GetMapping("/tsFallback")
    public String fallback4(){
        return "Service is not available";
    }

}
