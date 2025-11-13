package com.fonyou.prueba.exception;

import java.time.LocalDateTime;

import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import jakarta.servlet.http.HttpServletRequest;
import lombok.Getter;

/**
 * <b>ApiException.java</b>
 *
 * @version: v2.1
 * @descripcion: Excepción personalizada para errores
 * @author: Luis Alberto Alarcon Villa
 */
@Getter
public class ApiException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	private final EMensajeException option;
	private final transient ApiError body;
	private final String errorDetail;

	/**
	 * Constructor principal
	 *
	 * @param detalles detalles adicionales del error
	 * @param option   tipo de error (E400, E401, E403, E404, E500)
	 */
	public ApiException(String detalles, EMensajeException option) {
		super(option.getMensaje());
		this.option = option;
		this.body = ApiError.builder()
				.timestamp(LocalDateTime.now())
				.status(option.getCodigo())
				.error(option.getMensaje())
				.message(detalles)
				.path(getCurrentPath())
				.build();
		this.errorDetail = "";
	}

	/**
	 * Constructor con excepción anidada para preservar la causa original
	 *
	 * @param detalles detalles del error
	 * @param option   tipo de error
	 * @param cause    excepción original
	 */
	public ApiException(String detalles, EMensajeException option, Throwable cause) {
		super(option.getMensaje(), cause);
		this.option = option;
		this.body = ApiError.builder()
				.timestamp(LocalDateTime.now())
				.status(option.getCodigo())
				.error(option.getMensaje())
				.message(detalles)
				.path(getCurrentPath())
				.build();
		this.errorDetail = cause != null ? cause.getMessage() : "";
	}

	private static String getCurrentPath() {
		try {
			ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder
					.getRequestAttributes();

			if (attributes != null) {
				HttpServletRequest request = attributes.getRequest();
				return request.getRequestURI();
			}
		} catch (Exception e) {
			return "";
		}
		return "";
	}
}