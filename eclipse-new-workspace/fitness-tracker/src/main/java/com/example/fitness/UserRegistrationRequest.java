package com.example.fitness;

import jakarta.validation.constraints.*;

public class UserRegistrationRequest {
	@NotBlank(message = "Имя пользователя обязательно")
	@Size(min = 3, max = 20, message = "Имя пользователя должно быть от 3 до 20 символов")
	@Pattern(regexp = "^[a-zA-Z0-9_]+$", message = "Имя пользователя может содержать толькот буквы, цифрыи и _")
	private String username;
	
	@NotBlank(message = "Email обязателен")
	@Email(message = "Некорректный формат email")
	private String email;
	
	@NotBlank(message = "Пароль обязателен")
	@Size(min = 6, message = "пароль должен содержать минимум 6 символов")
	private String password;
	
	public UserRegistrationRequest() {}
	
	public UserRegistrationRequest(String username, String email, String password) {
		this.username = username;
		this.email = email;
		this.password = password;
	}
	
	public String getUsername() { return username; }
	public void setUsername(String username) { this.username = username; }
	
	public String getEmail() { return email; }
	public void setEmail(String email) { this.email = email; }
	
	public String getPassword() { return password; }
	public void setPasswordl(String password) { this.password = password; }
}
