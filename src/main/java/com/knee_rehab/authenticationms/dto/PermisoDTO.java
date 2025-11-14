package com.knee_rehab.authenticationms.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.UUID;

/**
 * Data Transfer Object para PermisoEntity.
 */
@Data
public class PermisoDTO {
    @NotNull
    @JsonProperty("permissionId")
    private UUID permisoId;

    @Size(max = 60)
    @NotNull
    @JsonProperty("name")
    private String nombre;

    @Size(max = 250)
    @NotNull
    @JsonProperty("description")
    private String descripcion;

    @NotNull
    @JsonProperty("status")
    private boolean estado;
}
