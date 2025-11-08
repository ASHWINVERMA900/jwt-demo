package com.example.JwtDemo.dto;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class LoginResponseDto {
    private String jwt;
    private long id;
}
