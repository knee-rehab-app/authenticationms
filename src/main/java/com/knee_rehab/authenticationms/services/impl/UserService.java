package com.knee_rehab.authenticationms.services.impl;

import com.knee_rehab.authenticationms.dto.UserDTO;
import com.knee_rehab.authenticationms.rest.UserServiceClient;
import com.knee_rehab.authenticationms.services.IUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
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
        UserDTO userDto = userServiceClient.findUserByEmail(email).getResultado();
        if (userDto == null) {
            throw new UsernameNotFoundException("Usuario no encontrado");
        }

        return new User(
                userDto.getEmail(),
                userDto.getContrasena(),
                Collections.singletonList(new SimpleGrantedAuthority(userDto.getRol().getNombre()))
        );
    }

    @Override
    public boolean validateCredentials(String email, String password) {
        UserDTO userDto = userServiceClient.findUserByEmail(email).getResultado();
        if (userDto != null) {
            return passwordEncoder.matches(password, userDto.getContrasena());
        }
        return false;
    }
}