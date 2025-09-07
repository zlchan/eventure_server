package com.example.eventure.controller;

import com.example.eventure.dto.LoginUserDto;
import com.example.eventure.dto.RegisterUserDto;
import com.example.eventure.entities.LoginResponse;
import com.example.eventure.entities.User;
import com.example.eventure.services.AuthenticationService;
import com.example.eventure.services.JwtService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/auth")
@RestController
@RequiredArgsConstructor
public class AuthenticationController {
    private final JwtService jwtService;
    private final AuthenticationService authenticationService;

    @PostMapping("/signup")
    public ResponseEntity<User> register(@RequestBody RegisterUserDto registerUserDto) {
        User registeredUser = authenticationService.signup(registerUserDto);

        return ResponseEntity.ok(registeredUser);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> authenticate(@RequestBody LoginUserDto loginUserDto) {
        User authenticatedUser = authenticationService.authenticate(loginUserDto);

        String jwtToken = jwtService.generateToken(authenticatedUser);

        LoginResponse loginResponse = new LoginResponse()
                .setToken(jwtToken)
                .setExpiresIn(jwtService.getExpirationTime());

        return ResponseEntity.ok(loginResponse);
    }


    @PostMapping("/logout")
    public ResponseEntity<Void> logout(
            HttpServletRequest request,
            HttpServletResponse response
    ) {
        // Clear any authentication tokens from the client
        clearAuthenticationTokens(response);

        // Return success status - frontend will handle redirect
        return ResponseEntity.ok().build();
    }

    private void clearAuthenticationTokens(HttpServletResponse response) {
        // Clear JWT cookie if you're using cookies
        Cookie jwtCookie = new Cookie("token", null);
        jwtCookie.setPath("/");
        jwtCookie.setHttpOnly(true);
        jwtCookie.setMaxAge(0); // Immediately expire
        response.addCookie(jwtCookie);
        response.setHeader("Authorization", "");
    }
}
