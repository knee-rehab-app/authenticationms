package com.knee_rehab.authenticationms.controller;

import com.knee_rehab.authenticationms.dto.JwtRefreshRequest;
import com.knee_rehab.authenticationms.dto.JwtRequest;
import com.knee_rehab.authenticationms.dto.JwtResponse;
import com.knee_rehab.authenticationms.security.JwtTokenUtil;
import com.knee_rehab.authenticationms.services.impl.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final PasswordEncoder passwordEncoder;

    private final JwtTokenUtil jwtTokenUtil;

    private final UserService userService;

    @PostMapping("/login")
    public ResponseEntity<JwtResponse> createAuthenticationToken(@RequestBody JwtRequest authenticationRequest) {
        try {
            UserDetails userDetails = userService.loadUserByUsername(authenticationRequest.getEmail());

            if (!passwordEncoder.matches(authenticationRequest.getPassword(), userDetails.getPassword())) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(new JwtResponse(null, null, "Invalid email or password",null));
            }

            final String token = jwtTokenUtil.generateToken(userDetails);
            final String refreshToken = jwtTokenUtil.generateRefreshToken(userDetails);
            return ResponseEntity.ok(new JwtResponse(token, refreshToken, "Authentication successful",userService.getUserInfoByEmail(authenticationRequest.getEmail())));

        } catch (UsernameNotFoundException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new JwtResponse(null, null, "Invalid email or password",null));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new JwtResponse(null, null, "Unexpected error: " + e.getMessage(),null));
        }
    }

    @PostMapping("/refresh-token")
    public ResponseEntity<JwtResponse> refreshToken(@RequestBody JwtRefreshRequest refreshRequest) {
        String email = jwtTokenUtil.getUsernameFromToken(refreshRequest.getRefreshToken());
        UserDetails userDetails = userService.loadUserByUsername(email);
        if (jwtTokenUtil.validateToken(refreshRequest.getRefreshToken(), userDetails)) {
            final String newToken = jwtTokenUtil.generateToken(userDetails);
            final String newRefreshToken = jwtTokenUtil.generateRefreshToken(userDetails);
            return ResponseEntity.ok(new JwtResponse(newToken, newRefreshToken, "Authentication successful",userService.getUserInfoByEmail(email)));
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new JwtResponse(null, null, "Invalid refresh token",null));
        }
    }
}
