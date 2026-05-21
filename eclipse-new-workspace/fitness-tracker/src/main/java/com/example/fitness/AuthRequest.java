package com.example.fitness;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class AuthRequest {
	@NotBlank(message = "Имя пользователя обязательно")
	@Size(min = 1, max = 20, message = "Имя пользователя должно быть от 1 до 20 символов")
	private String username;
	
	@NotBlank(message = "Email обязателен")
	@Email(message = "Некорректный формат Email")
	private String email;
	
	@NotBlank(message = "Пароль обязателен")
	@Size(min = 6, message = "Пароль должен содержать минимум 6 символов")
	private String password;
	
	public AuthRequest( ) {}
	
	public AuthRequest(String username, String email, String password) {
		this.username = username;
		this.password = password;
		this.email = email;
	}
	
	public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    
    @Override
    public String toString() {
        return "AuthRequest{" +
                "username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", password='[PROTECTED]'" +
                '}';
    }
}
