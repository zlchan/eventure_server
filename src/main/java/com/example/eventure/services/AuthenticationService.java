package com.example.eventure.services;

import com.example.eventure.dto.LoginUserDto;
import com.example.eventure.dto.RegisterUserDto;
import com.example.eventure.entities.User;
import com.example.eventure.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    public User signup(RegisterUserDto registerUserDto) {
        String encodedPassword = passwordEncoder.encode(registerUserDto.getPassword());

        User user = new User()
                .setUsername(registerUserDto.getUsername())
                .setEmail(registerUserDto.getEmail())
                .setPassword(encodedPassword);

        return userRepository.save(user);
    }

    public User authenticate(LoginUserDto loginUserDto) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginUserDto.getUsername(),
                        loginUserDto.getPassword()
                )
        );

        return userRepository.findByUsername(loginUserDto.getUsername())
                .orElseThrow();
    }
}
