package com.knee_rehab.authenticationms.dto;

import lombok.Data;

@Data
public class JwtRequest {

    private String email;

    private String password;
}
