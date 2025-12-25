package com.springProject.rateLimiter.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/demo")
public class testApis {
    
    @GetMapping("/test1")
    public ResponseEntity<?> demoMessage(){
        return new ResponseEntity<>("working good", HttpStatus.OK);
    }
}
