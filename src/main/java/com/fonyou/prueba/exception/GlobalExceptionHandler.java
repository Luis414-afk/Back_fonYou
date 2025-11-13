package com.fonyou.prueba.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.NoHandlerFoundException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

/**
 * <b>GlobalExceptionHandler.java</b>
 *
 * @version: 2.0
 * @descripcion: Manejador global de excepciones
 * @author: Luis Alberto Alarcón Villa
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

	/**
	 * Maneja excepciones personalizadas ApiException
	 */
	@ExceptionHandler(ApiException.class)
	public ResponseEntity<ApiError> handleApiException(ApiException ex, HttpServletRequest request) {
		log.error("ApiException capturada: {} - Path: {}", ex.getMessage(), request.getRequestURI(), ex);
		
		HttpStatus status = switch (ex.getOption()) {
			case E400 -> HttpStatus.BAD_REQUEST;
			case E401 -> HttpStatus.UNAUTHORIZED;
			case E403 -> HttpStatus.FORBIDDEN;
			case E404 -> HttpStatus.NOT_FOUND;
			case E500 -> HttpStatus.INTERNAL_SERVER_ERROR;
			default -> HttpStatus.INTERNAL_SERVER_ERROR;
		};

		return new ResponseEntity<>(ex.getBody(), status);
	}

	/**
	 * Maneja errores de validación (@Valid, @Validated)
	 */
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiError> handleValidationException(
			MethodArgumentNotValidException ex, 
			HttpServletRequest request) {
		
		log.error("Error de validación en: {}", request.getRequestURI());
		
		Map<String, String> errores = new HashMap<>();
		ex.getBindingResult().getAllErrors().forEach(error -> {
			String campo = ((FieldError) error).getField();
			String mensaje = error.getDefaultMessage();
			errores.put(campo, mensaje);
		});

		ApiError apiError = ApiError.builder()
				.timestamp(LocalDateTime.now())
				.status(HttpStatus.BAD_REQUEST.value())
				.error("Error de Validación")
				.message("Errores en los campos: " + errores.toString())
				.path(request.getRequestURI())
				.build();

		return new ResponseEntity<>(apiError, HttpStatus.BAD_REQUEST);
	}

	/**
	 * Maneja parámetros faltantes en la petición
	 */
	@ExceptionHandler(MissingServletRequestParameterException.class)
	public ResponseEntity<ApiError> handleMissingParams(
			MissingServletRequestParameterException ex,
			HttpServletRequest request) {
		
		log.error("Parámetro faltante: {} - Path: {}", ex.getParameterName(), request.getRequestURI());

		ApiError apiError = ApiError.builder()
				.timestamp(LocalDateTime.now())
				.status(HttpStatus.BAD_REQUEST.value())
				.error("Parámetro Faltante")
				.message("El parámetro '" + ex.getParameterName() + "' es requerido")
				.path(request.getRequestURI())
				.build();

		return new ResponseEntity<>(apiError, HttpStatus.BAD_REQUEST);
	}

	/**
	 * Maneja errores de tipo de dato incorrecto en parámetros
	 */
	@ExceptionHandler(MethodArgumentTypeMismatchException.class)
	public ResponseEntity<ApiError> handleTypeMismatch(
			MethodArgumentTypeMismatchException ex,
			HttpServletRequest request) {
		
		log.error("Error de tipo en parámetro: {} - Path: {}", ex.getName(), request.getRequestURI());

		String mensaje = String.format("El parámetro '%s' debe ser de tipo %s", 
				ex.getName(), 
				ex.getRequiredType() != null ? ex.getRequiredType().getSimpleName() : "desconocido");

		ApiError apiError = ApiError.builder()
				.timestamp(LocalDateTime.now())
				.status(HttpStatus.BAD_REQUEST.value())
				.error("Tipo de Dato Incorrecto")
				.message(mensaje)
				.path(request.getRequestURI())
				.build();

		return new ResponseEntity<>(apiError, HttpStatus.BAD_REQUEST);
	}

	/**
	 * Maneja JSON mal formado o no legible
	 */
	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<ApiError> handleHttpMessageNotReadable(
			HttpMessageNotReadableException ex,
			HttpServletRequest request) {
		
		log.error("Error al leer el cuerpo de la petición: {}", request.getRequestURI(), ex);

		ApiError apiError = ApiError.builder()
				.timestamp(LocalDateTime.now())
				.status(HttpStatus.BAD_REQUEST.value())
				.error("Formato Inválido")
				.message("El formato del JSON es inválido o contiene datos incorrectos")
				.path(request.getRequestURI())
				.build();

		return new ResponseEntity<>(apiError, HttpStatus.BAD_REQUEST);
	}

	/**
	 * Maneja métodos HTTP no soportados
	 */
	@ExceptionHandler(HttpRequestMethodNotSupportedException.class)
	public ResponseEntity<ApiError> handleMethodNotSupported(
			HttpRequestMethodNotSupportedException ex,
			HttpServletRequest request) {
		
		log.error("Método HTTP no soportado: {} - Path: {}", ex.getMethod(), request.getRequestURI());

		String mensaje = String.format("El método %s no está soportado para esta ruta. Métodos permitidos: %s",
				ex.getMethod(),
				ex.getSupportedHttpMethods());

		ApiError apiError = ApiError.builder()
				.timestamp(LocalDateTime.now())
				.status(HttpStatus.METHOD_NOT_ALLOWED.value())
				.error("Método No Permitido")
				.message(mensaje)
				.path(request.getRequestURI())
				.build();

		return new ResponseEntity<>(apiError, HttpStatus.METHOD_NOT_ALLOWED);
	}

	/**
	 * Maneja rutas no encontradas (404)
	 */
	@ExceptionHandler({NoHandlerFoundException.class, NoResourceFoundException.class})
	public ResponseEntity<ApiError> handleNotFound(
			Exception ex,
			HttpServletRequest request) {
		
		log.error("Recurso no encontrado: {}", request.getRequestURI());

		ApiError apiError = ApiError.builder()
				.timestamp(LocalDateTime.now())
				.status(HttpStatus.NOT_FOUND.value())
				.error("Recurso No Encontrado")
				.message("La ruta solicitada no existe")
				.path(request.getRequestURI())
				.build();

		return new ResponseEntity<>(apiError, HttpStatus.NOT_FOUND);
	}

	/**
	 * Maneja IllegalArgumentException
	 */
	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<ApiError> handleIllegalArgument(
			IllegalArgumentException ex,
			HttpServletRequest request) {
		
		log.error("Argumento ilegal: {} - Path: {}", ex.getMessage(), request.getRequestURI());

		ApiError apiError = ApiError.builder()
				.timestamp(LocalDateTime.now())
				.status(HttpStatus.BAD_REQUEST.value())
				.error("Argumento Inválido")
				.message(ex.getMessage())
				.path(request.getRequestURI())
				.build();

		return new ResponseEntity<>(apiError, HttpStatus.BAD_REQUEST);
	}

	/**
	 * Maneja todas las demás excepciones no capturadas
	 */
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiError> handleGlobalException(
			Exception ex,
			HttpServletRequest request) {
		
		log.error("Error no controlado: {} - Path: {}", ex.getMessage(), request.getRequestURI(), ex);

		ApiError apiError = ApiError.builder()
				.timestamp(LocalDateTime.now())
				.status(HttpStatus.INTERNAL_SERVER_ERROR.value())
				.error("Error Interno del Servidor")
				.message("Ha ocurrido un error inesperado. Por favor, contacte al administrador.")
				.path(request.getRequestURI())
				.build();

		return new ResponseEntity<>(apiError, HttpStatus.INTERNAL_SERVER_ERROR);
	}
}