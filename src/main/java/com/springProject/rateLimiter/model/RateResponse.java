package com.springProject.rateLimiter.model;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter

public class RateResponse {
    boolean result;
    long retryTime;
}
