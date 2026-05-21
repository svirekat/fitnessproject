package com.example.fitness;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/user")
public class UserController {
    
	@Autowired
    private AuthService authService;
	
    @GetMapping("/profile")
    public Map<String, Object> getProfile() {
        Map<String, Object> response = new HashMap<>();
        User currentUser = authService.getCurrentUser(); 
        
        if (currentUser != null) {
        	response.put("success", true);
        	response.put("profile", new UserDTO(currentUser));
        } else {
        	response.put("success", false);
        	response.put("message", "пользователь не авторизован");
        }
        return response;
    }
    
    // обновление профиля
    @PutMapping("/profile")
    public Map<String, Object> updateProfile(@Valid @RequestBody  UserProfileUpdateRequest profileUpdate) {
    	Map<String, Object> response = new HashMap<>();
    	
    	User currentUser = authService.getCurrentUser(); 
    	
    	if (currentUser != null) {
    		try {
                if (profileUpdate.getUsername() != null) currentUser.setUsername(profileUpdate.getUsername());
                if (profileUpdate.getAge() != null) currentUser.setAge(profileUpdate.getAge());
                if (profileUpdate.getGender() != null) currentUser.setGender(profileUpdate.getGender());
                if (profileUpdate.getHeight() != null) currentUser.setHeight(profileUpdate.getHeight());
                if (profileUpdate.getWeight() != null) currentUser.setWeight(profileUpdate.getWeight());
                if (profileUpdate.getFitnessLevel() != null) currentUser.setFitnessLevel(profileUpdate.getFitnessLevel());
    			
                User updatedUser = authService.updateUser(currentUser);
                response.put("success", true);
                response.put("message", "Профиль успешно обновлён!");
                response.put("profile", new UserDTO(updatedUser));
            } catch(RuntimeException e) {
                response.put("success", false);
                response.put("message", e.getMessage());
            }
        } else {
            response.put("success", false);
            response.put("message", "Пользователь не авторизован");
        }
        return response;
    }
    
    // удаление профиля по ID
    @DeleteMapping("/{userId}")
    public ResponseEntity<?> deleteUserById(@PathVariable Long userId) {
    	boolean deleted = authService.deleteUserById(userId);
    	if (deleted) {
    		return ResponseEntity.ok()
    				.body(Map.of("message", "Пользователь успешно удалён", "userId", userId));
    	} else {
    		return ResponseEntity.status(HttpStatus.NOT_FOUND)
    				.body(Map.of("error", "Пользователь с ID " + userId + " не найден")); 
    	}
    }
    
 // удаление профиля по username
    @DeleteMapping("/by-username/{username}")
    public ResponseEntity<?> deleteUserByUsername(@PathVariable String username) {
    	boolean deleted = authService.deleteUserByUsername(username);
    	if (deleted) {
    		return ResponseEntity.ok()
    				.body(Map.of("message", "Пользователь " + username + " успешно удалён"));
    	} else {
    		return ResponseEntity.status(HttpStatus.NOT_FOUND)
    				.body(Map.of("error", "Пользователь  " + username + " не найден")); 
    	}
    }
    
    @GetMapping
    public ResponseEntity<List<UserDTO>> getAllUsers() {
        List<User> users = authService.getAllUsers();
        List<UserDTO> userDTOs = users.stream().map(UserDTO::new).collect(Collectors.toList());
        return ResponseEntity.ok(userDTOs);
    }
}