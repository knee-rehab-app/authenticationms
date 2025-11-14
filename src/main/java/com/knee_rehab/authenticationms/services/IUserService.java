package com.knee_rehab.authenticationms.services;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

public interface IUserService {

    UserDetails loadUserByUsername(String username) throws UsernameNotFoundException;

    boolean validateCredentials(String username, String password);
}
