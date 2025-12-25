package com.springProject.rateLimiter.service;

import com.springProject.rateLimiter.model.*;
import com.springProject.rateLimiter.repository.UserRepository;
import com.springProject.rateLimiter.util.JwtUtil;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {


    AuthenticationManager authenticationManager;
    JwtUtil jwtUtil;
    UserRepository userRepository;
    PasswordEncoder passwordEncoder;
    public AuthService(AuthenticationManager authenticationManager,
                       JwtUtil jwtUtil,
                       PasswordEncoder passwordEncoder,
                       UserRepository userRepository) {

        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
        this.userRepository = userRepository;
    }
    public ApiResponse authenticate(UserDto userDto){

        try{
            Authentication auth =authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(userDto.getUsername(),userDto.getPassword())
            );

            // return jwt
            CustomUserdetails user= (CustomUserdetails) auth.getPrincipal();

            String token= jwtUtil.build(user);

            return new ApiResponse(true,"Login Successfully",token);

        } catch (AuthenticationException e) {
            return new ApiResponse(false,e.getMessage(),null);
        }
    }

    @Transactional
    public SignUpDto signUp(UserDto userDto){

        if(userRepository.existsByUsername(userDto.getUsername())){
            return new SignUpDto(null,null,"User with this username already exist ");
        }

        String hashed=passwordEncoder.encode(userDto.getPassword());

       User user=User.builder()
               .username(userDto.getUsername())
               .password(hashed)
               .build();

       userRepository.save(user);

       return new SignUpDto(user.getId(),user.getUsername(),"User successfully created");


    }
}
