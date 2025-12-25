package com.springProject.rateLimiter.controller;

import com.springProject.rateLimiter.model.ApiResponse;
import com.springProject.rateLimiter.model.SignUpDto;
import com.springProject.rateLimiter.model.UserDto;
import com.springProject.rateLimiter.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/public")
public class loginAndSignUp {

    @Autowired
    AuthService authService;
    @PostMapping("/signUp")
    public ResponseEntity<SignUpDto> createUser(@RequestBody UserDto userDto){
        SignUpDto signUpDto=authService.signUp(userDto);

        return new ResponseEntity<>(signUpDto,HttpStatus.OK);
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse> userLogin(@RequestBody UserDto userDto){
        ApiResponse signUpDto=authService.authenticate(userDto);

        return  new ResponseEntity<>(signUpDto,HttpStatus.OK);

    }

}
