package com.example.fitness;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.EmptyResultDataAccessException;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	// обработка ошибок валидации
	@ExceptionHandler (MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, Object>> handleValidationExceptions(
			MethodArgumentNotValidException ex) {
		
		Map<String, Object> response = new HashMap<>();
		Map<String, String> errors = new HashMap<>();
		
		ex.getBindingResult().getFieldErrors().forEach(error -> {
			errors.put(error.getField(), error.getDefaultMessage());
		});
		
		response.put("success", false);
		response.put("message", "Ошибки валидации данных");
		response.put("errors", errors);
		
		return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<Map<String, String>> handleDataIntegrityViolation(DataIntegrityViolationException ex) {
		Map<String, String> error = new HashMap<>();
		error.put("error", "Невозможно удалить пользователя. Возможно, есть связанные данные");
		return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
	}
	
	@ExceptionHandler(EmptyResultDataAccessException.class)
	public ResponseEntity<Map<String, String>> handleEmptyResultDataAccess(EmptyResultDataAccessException ex) {
		Map<String, String> error = new HashMap<>();
		error.put("error", "Пользователь не найден");
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
	}
	
	@ExceptionHandler(IllegalArgumentException.class) 
	public ResponseEntity<Map<String, String>> handleIllegalArgument(IllegalArgumentException ex) {
		Map<String, String> error = new HashMap<>();
		error.put("error", ex.getMessage());
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
	}
	
	// обработка общих исключений 
	@ExceptionHandler(RuntimeException.class)
	public ResponseEntity<Map<String, Object>> handleRuntimeException (RuntimeException ex) {
		Map<String, Object> response = new HashMap<>();
		response.put("success", false);
		response.put("message", ex.getMessage());
		return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
	}
	
	// обработка ошибок прерывания 
	public ResponseEntity<Map<String, String>> handleInterruptedException(InterruptedException ex) {
		Map<String, String> error = new HashMap<>();
		error.put("error", "операция была прервана");
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
	}
	
	// обработка остальных исключений
	@ExceptionHandler(Exception.class)
	public ResponseEntity<Map<String, Object>> handleException (Exception ex) {
		Map<String, Object> response = new HashMap<>();
		response.put("success", false);
		response.put("message", "Внутренняя ошибка сервера");
		response.put("error", ex.getMessage());
		return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
	}
}
