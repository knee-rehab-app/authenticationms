package com.knee_rehab.authenticationms.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.Date;
import java.util.UUID;

/**
 * Data Transfer Object para UsuarioEntity.
 */
@Data
public class UserDTO {

    @NotNull
    @JsonProperty("userId")
    private UUID usuarioId;

    @Size(max = 60)
    @NotNull
    @JsonProperty("firstName")
    private String nombre;

    @Size(max = 60)
    @NotNull
    @JsonProperty("lastName")
    private String apellidos;

    @Email
    @Size(max = 60)
    @NotNull
    @JsonProperty("email")
    private String email;

    @Size(max = 60)
    @NotNull
    @JsonProperty("password")
    private String contrasena;

    @Size(max = 60)
    @JsonProperty("socialNetwork")
    private String redSocial;

    @NotNull
    @JsonProperty("isActive")
    private boolean estado;

    @JsonProperty("createdAt")
    private Date fechaCreacion;

    @JsonProperty("createdBy")
    private UUID creadoPorUsuario;

    @JsonProperty("updatedAt")
    private Date fechaModificacion;

    @JsonProperty("updatedBy")
    private UUID modificadoPorUsuario;

    @JsonProperty("role")
    private RolDTO rol;

}
