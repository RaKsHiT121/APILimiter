package com.springProject.rateLimiter.model;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SignUpDto {

    private Long id;
    private String username;
    private String message;

}
