package com.example.fitness;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import jakarta.servlet.http.HttpSession;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class AuthService {
    
	private static final Logger log = LoggerFactory.getLogger(AuthService.class);
	
	@Autowired
    private UserRepository userRepository;
	
	@Autowired
	private PasswordService passwordService;
	
	@Autowired
	private AchievementService achievementService;
	
    private static final String SESSION_USER_ID = "userId";
    
    private HttpSession getSession() {
        ServletRequestAttributes attr = (ServletRequestAttributes) RequestContextHolder.currentRequestAttributes();
        return attr.getRequest().getSession(true);
    }
    
    // регистрация с хэшированием пароля
    public User register(String username, String email, String plainPassword) {
        // проверка уникальности email
        if (userRepository.existsByEmail(email)) {
            throw new RuntimeException("Пользователь с таким email уже существует");
        }
            
        // проверка уникальности username
        if (userRepository.existsByUsername(username)) {
            throw new RuntimeException("Пользователь с таким именем уже существует");
        }
        
        // хэширование пароля
        String hashedPassword = passwordService.hashPassword(plainPassword);
        
        // создание нового пользователя 
        User newUser = new User(username, email, hashedPassword);
        User savedUser = userRepository.save(newUser);
        
        // Инициализация достижений для нового пользователя
        achievementService.initializeUserAchievements(savedUser.getId());
        
        System.out.println("Зарегистрированный новый пользователь: " + username);
        System.out.println("Хэшированный новый пароль: " + hashedPassword);
        
        return savedUser;
    }
    
    public User login(String email, String plainPassword) {
        Optional<User> foundUser = userRepository.findByEmail(email);
    	
        if (foundUser.isPresent()) {
        	User user = foundUser.get();
        	
        	if (passwordService.checkPassword(plainPassword, user.getPassword())) {
        		// сохраняем пользователя в сессии
        		HttpSession session = getSession();
        		session.setAttribute(SESSION_USER_ID, user.getId());
        		
                System.out.println("Пользователь вошёл: " + user.getUsername());
                System.out.println("Пароль проверен успешно");
                
                return user;
        	}
        	else {
        		System.out.println("Неверный пароль для пользователя");
        	}
        }	
        else {
        	System.out.println("Пользователь не найден");
        }
        throw new RuntimeException("Неверный email или пароль");
    }
    
    
    public void logout() {
        HttpSession session = getSession();
        session.invalidate();
        System.out.println("Пользователь вышел");
    }
    
    public User getCurrentUser() {
        HttpSession session = getSession();
        Long userId = (Long) session.getAttribute(SESSION_USER_ID);
        
        if (userId != null) {
            Optional<User> user = userRepository.findById(userId);
            return user.orElse(null);
        }
        System.out.println(" Пользователь не найден в сессии");
        return null;
    }
    
    public boolean isAuthenticated() {
        return getCurrentUser() != null;
    }
    
    public Long getCurrentUserId() {
    	User user = getCurrentUser();
    	return user != null ? user.getId() : null; 
    }
    
    public User updateUser(User user) {
        if (userRepository.existsById(user.getId())) {
            return userRepository.save(user);
        } else {
            throw new RuntimeException("Пользователь не найден");
        }
    }
    
    public Optional<User> getUserById(Long id) {
    	return userRepository.findById(id);
    }
    
    public boolean changePassword(Long userId, String currentPassword, String newPassword) {
    	Optional<User> userOpt = userRepository.findById(userId);
    	
    	if (userOpt.isPresent()) {
    		User user = userOpt.get();
    		
    		if (passwordService.checkPassword(currentPassword, user.getPassword())) {
    			String newHashedPassword = passwordService.hashPassword(newPassword);
    			user.setPassword(newHashedPassword);
    			userRepository.save(user);
    			
    			System.out.println("Пароль изменён для пользователя " + user.getUsername());
    			return true;
    		}
    	}
    	return false;
    }
    
    public boolean deleteUserById(Long userId) {
    	Optional<User> user = userRepository.findById(userId);
    	if (user.isPresent()) {
    		userRepository.deleteById(userId);
    		log.info("Пользователь удалён: ID={} Username={}", userId, user.get().getUsername());
    		return true;
    	}
    	log.warn("Попытка удаления несуществующего пользователя: ID={}", userId);
    	return false;
    }
    
    public boolean deleteUserByUsername(String username) {
    	Optional<User> user = userRepository.findByUsername(username);
    	if (user.isPresent()) {
    		userRepository.delete(user.get());
    		return true;
    	}
    	return false;
    }
    
    public boolean deleteUserByEmail(String email) {
    	Optional<User> user = userRepository.findByEmail(email);
    	if (user.isPresent()) {
    		userRepository.delete(user.get());
    		return true;
    	}
    	return false;
    }
    
    public List<User> getAllUsers() {
    	return userRepository.findAll();    
    	}
}