package com.example.JwtDemo.service;

import com.example.JwtDemo.dto.LoginRequestDto;
import com.example.JwtDemo.dto.LoginResponseDto;
import com.example.JwtDemo.dto.SignupResponsedto;
import com.example.JwtDemo.entities.User;
import com.example.JwtDemo.repository.UserRepository;
import com.example.JwtDemo.securityConfig.AuthUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final AuthUtil authUtil;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public LoginResponseDto login(LoginRequestDto loginRequestDto){
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequestDto.getUsername(), loginRequestDto.getPassword()));
       User user =  (User)  authentication.getPrincipal();
       String token = authUtil.generateAccessToken(user);
return new LoginResponseDto(token, user.getId());
    }

    public SignupResponsedto signup(LoginRequestDto signupRequestDto){
       User user = userRepository.findByUsername(signupRequestDto.getUsername()).orElse(null);
       if(user != null){
           throw  new RuntimeException("User already exists");
       }
       user = userRepository.save(
               User.builder()
                       .username(signupRequestDto.getUsername())
                       .password(passwordEncoder.encode(signupRequestDto.getPassword()))
                       .build()
       );
       return new SignupResponsedto(user.getId(), user.getUsername());
    }

}
