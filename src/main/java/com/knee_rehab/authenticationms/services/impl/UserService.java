package com.knee_rehab.authenticationms.services.impl;

import com.knee_rehab.authenticationms.dto.UserDTO;
import com.knee_rehab.authenticationms.dto.UserInfoDTO;
import com.knee_rehab.authenticationms.rest.UserServiceClient;
import com.knee_rehab.authenticationms.services.IUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
@RequiredArgsConstructor
public class UserService implements IUserService, UserDetailsService {

    private final UserServiceClient userServiceClient;
    @Lazy
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        var response = userServiceClient.findUserByEmail(email);
        System.out.println("Informacion" + response);
        var userMs = response != null ? response.getData() : null;

        System.out.println(response);
        System.out.println(userMs);

        if (userMs == null) {
            throw new UsernameNotFoundException("Usuario no encontrado");
        }

        var authority = new SimpleGrantedAuthority(
                userMs.getRol() != null ? userMs.getRol().getName() : "USER");

        return new org.springframework.security.core.userdetails.User(
                userMs.getEmail(),
                userMs.getPassword(),
                Collections.singletonList(authority)
        );
    }

    @Override
    public boolean validateCredentials(String email, String password) {
        var response = userServiceClient.findUserByEmail(email);
        var userMs = response != null ? response.getData() : null;

        System.out.println(response);
        System.out.println(userMs);

        if (userMs == null) return false;
        // OJO: si userMs.getPassword() viene en texto plano, esto fallará con BCrypt.
        return passwordEncoder.matches(password, userMs.getPassword());
    }

    public UserInfoDTO getUserInfoByEmail(String email) {
        var response = userServiceClient.findUserByEmail(email);
        var userMs = response != null ? response.getData():null;
        if (userMs == null ) return null;

        var roleName = (userMs.getRol() != null && userMs.getRol().getName() != null)
                ? userMs.getRol().getName() : "not found";

        var fullName = userMs.getName() + " " + userMs.getLastName();
        return new UserInfoDTO(fullName,userMs.getEmail(), roleName);
    }

}