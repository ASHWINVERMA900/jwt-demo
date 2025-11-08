package com.example.JwtDemo.controller;

import com.example.JwtDemo.dto.LoginRequestDto;
import com.example.JwtDemo.dto.LoginResponseDto;
import com.example.JwtDemo.dto.SignupRequestDto;
import com.example.JwtDemo.dto.SignupResponsedto;
import com.example.JwtDemo.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto loginRequestDto){
        return ResponseEntity.ok(authService.login(loginRequestDto));
    }

    @PostMapping("/signup")
    public ResponseEntity<SignupResponsedto> signup(@RequestBody LoginRequestDto  signupRequestDto){
        return ResponseEntity.ok(authService.signup(signupRequestDto));
        //Ashwin
    }
}
