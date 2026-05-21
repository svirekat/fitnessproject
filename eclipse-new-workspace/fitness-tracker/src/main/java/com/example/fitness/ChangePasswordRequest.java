package com.example.fitness;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ChangePasswordRequest {

	@NotBlank(message = "Текущий пароль обязателен")
	private String currentPassword;
	
	@NotBlank(message = "Новый пароль обязателен")
	@Size(min = 6, message = "Новый пароль должен содержать минимум 6 символов")
	private String newPassword;
	
	public ChangePasswordRequest() { }
	
	public ChangePasswordRequest(String currentPassword, String newPassword) {
		this.currentPassword = currentPassword;
		this.newPassword = newPassword;
	}
	
	public String getCurrentPassword() { return currentPassword; }
	public void setCurrentPassword(String currentPassword) { this.currentPassword = currentPassword; }
	
	public String getNewPassword() { return newPassword; }
	public void setNewPassword(String newPassword) { this.newPassword = newPassword; }
}
