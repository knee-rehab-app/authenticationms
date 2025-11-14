package com.knee_rehab.authenticationms.responses;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Clase para el Response de los Controladores
 * @param <T>
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class GeneralResponse<T> {

    private boolean error;

    private String descripcionRespuesta;

    private T resultado;
}
