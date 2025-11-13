package com.fonyou.prueba.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * <b>EMensajeException.java</b>
 *
 * @version: Exception 1.0
 * @descripcion: Clase Mensaje Exception
 * @author: Luis Alberto Alarcón Villa
 */
@Getter
@AllArgsConstructor
public enum EMensajeException {
  E400(400,"Parametros no validos, por favor valide su informacion.","INFOTEC-MUA-400"),
  E401(401,"No estas autorizado, favor de validar","INFOTEC-MUA-401"),
  E403(403,"Acceso a recurso no permitido, favor de validar.","INFOTEC-MUA-403"),
  E404(404,"Informacion no encontrada, favor de validar.","INFOTEC-MUA-404"),
  E500(500,"Problema interno en el servidor, favor de validar.","INFOTEC-MUA-500");
  private int codigo;
  private String mensaje;
  private String info;
}
