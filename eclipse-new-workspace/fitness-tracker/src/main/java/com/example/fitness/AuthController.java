package com.example.fitness;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;
    
    // регистрация
    @PostMapping("/register")
    public Map<String, Object> register(@Valid @RequestBody UserRegistrationRequest registrationRequest) {
        Map<String, Object> response = new HashMap<>();
        try {
	        User newUser = authService.register(
	        		registrationRequest.getUsername(), 
	        		registrationRequest.getEmail(), 
	        		registrationRequest.getPassword()
	        );
	        
	        response.put("success", true);
	        response.put("message", "Регистрация успешна");
	        response.put("user", new UserDTO(newUser));
        } catch (RuntimeException e)  {
        	response.put("success", false);
        	response.put("message", e.getMessage());
        }
        return response;
    }
      
   
    // вход
    @PostMapping("/login")
    public Map<String, Object> login(@Valid @RequestBody UserLoginRequest loginRequest) {
        Map<String, Object> response = new HashMap<>();
        
        try  {
	        User user = authService.login(loginRequest.getEmail(), loginRequest.getPassword());
	        
	        response.put("success", true);
	        response.put("message", "Вход выполнен");
	        response.put("user", new UserDTO(user));
        } catch (RuntimeException e) {
        	response.put("success", false);
        	response.put("message", e.getMessage());
        }
        return response;
    }
    
    @GetMapping("/check")
    public Map<String, Object> check() {
        Map<String, Object> response = new HashMap<>();
        User currentUser = authService.getCurrentUser();   
        
        if (currentUser != null ) {
        	response.put("authenticated", true);
        	response.put("user", new UserDTO(currentUser));
        } else {
        	response.put("authenticated", true);
        	response.put("message", "Пользователь не авторизован");
        }
        return response;
    }
    
    // выход 
    @PostMapping("/logout")
    public Map<String, Object> logout() {
        Map<String, Object> response = new HashMap<>();
        authService.logout();
        response.put("success", true);
        response.put("message", "Выход выполнен");
        return response;
    }
    
    @PostMapping("/change-password")
    public Map<String, Object> changePassword(@Valid @RequestBody ChangePasswordRequest passwordRequest) {
    	Map<String, Object> response = new HashMap<>();
    	
    	try {
    		User currentUser = authService.getCurrentUser();
    		if (currentUser == null) {
    			response.put("success", false);
    			response.put("message", "Пользователь не авторизован");
    			return response;
    		}
    		
    		boolean passwordChanged = authService.changePassword(
    				currentUser.getId(), 
    				passwordRequest.getCurrentPassword(), 
    				passwordRequest.getNewPassword()
    		);
    		
    		if (passwordChanged) {
    			response.put("success", true);
    			response.put("message", "Пароль успешно изменён");
    		} else {
    			response.put("success", false);
    			response.put("message", "Текущий пароль неверен");
    		}
    	} catch (Exception e){
    		response.put("success", false);
			response.put("message", "Ошибка при смене пароля: " + e.getMessage());
    	}
    	
    	return response;
    }
}