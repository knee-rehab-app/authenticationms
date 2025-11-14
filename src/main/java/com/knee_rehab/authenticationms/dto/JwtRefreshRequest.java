package com.knee_rehab.authenticationms.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class JwtRefreshRequest {

    private String refreshToken;
}
