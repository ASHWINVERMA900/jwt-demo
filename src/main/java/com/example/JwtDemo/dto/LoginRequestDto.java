package com.example.JwtDemo.dto;

import lombok.Data;
import org.hibernate.dialect.function.DB2SubstringFunction;

@Data
public class LoginRequestDto {
    private String username;
    private String password;
}
