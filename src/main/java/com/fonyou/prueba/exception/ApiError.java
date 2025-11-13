package com.fonyou.prueba.exception;

import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

/**
 * <b>ApiError.java</b>
 *
 * @version: 1.0
 * @descripcion: Clase ApiError
 * @author: Luis Alberto Alarcón Villa
 */
@Getter
@Setter
@Builder
public class ApiError {
    private LocalDateTime timestamp;
    private int status;
    private String error;
    private String message;
    private String path;
}
