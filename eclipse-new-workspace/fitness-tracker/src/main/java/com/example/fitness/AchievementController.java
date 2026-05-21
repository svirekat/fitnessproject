package com.example.fitness;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users/{userId}/achievements")
public class AchievementController {

	@Autowired
	private AchievementService achievementService;
	
	// инициализация достижения 
	@PostMapping("/initialize")
	public ResponseEntity<?> initializeAchievements(@PathVariable Long userId) {
		try {
			achievementService.initializeUserAchievements(userId);
			return ResponseEntity.ok().body(Map.of("message", "достижения успешно инициализированы"));
		} catch(IllegalArgumentException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", e.getMessage()));
		}
	}
	
	// получение всех достижений пользователя с группировкой
	@GetMapping
	public ResponseEntity<?> getUserAchievements(@PathVariable Long userId) {
		try {
			AchievementSummary summary = achievementService.getUserAchievements(userId);
			return ResponseEntity.ok(summary);
		} catch(IllegalArgumentException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", e.getMessage()));
		}
		
	}
	
	// получение всех выполненных достижений
	@GetMapping("/earned")
	public ResponseEntity<?> getEarnedAchievements(@PathVariable Long userId) {
		try {
	        List<UserAchievementDTO> earnedAchievements = achievementService.getEarnedAchievements(userId);
	        return ResponseEntity.ok(earnedAchievements);
	    } catch(IllegalArgumentException e) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", e.getMessage()));
	    }
	}
	
	// получение статистики достижений
	@GetMapping("/stats")
	public ResponseEntity<?> getAchievementStats(@PathVariable Long userId) {
		try {
			AchievementStats stats = achievementService.getAchievementStats(userId);
			return ResponseEntity.ok(stats);
		} catch(IllegalArgumentException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", e.getMessage()));
		}
	}
	
	// обновление прогресса достижения (для тестирования)
	@PostMapping("/{achievementId}/progress")
	public ResponseEntity<?> updateAchievementProgress(
	        @PathVariable Long userId,
	        @PathVariable Long achievementId,
	        @RequestBody Map<String, Integer> progressRequest) {
	    try {
	        Integer progress = progressRequest.get("progress");
	        if (progress == null) {
	            return ResponseEntity.badRequest().body(Map.of("error", "параметр 'progress' обязателен"));
	        }
	        UserAchievementDTO updated = achievementService.updateAchievementProgress(userId, achievementId, progress);
	        return ResponseEntity.ok(updated);
	    } catch(IllegalArgumentException e) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", e.getMessage()));
	    }
	}
}
