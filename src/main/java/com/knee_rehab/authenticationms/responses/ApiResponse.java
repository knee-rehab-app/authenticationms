package com.knee_rehab.authenticationms.responses;

import lombok.Builder;
import lombok.Data;

/**
 * Clase para el APIResponse
 */
@Data
@Builder
public class ApiResponse {

    private String message;

    private boolean success;

    private String status;
}
