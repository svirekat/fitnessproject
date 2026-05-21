package com.example.fitness;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;


//import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users/{userId}/workouts")
public class WorkoutController {

	private static final Logger log = LoggerFactory.getLogger(WorkoutController.class);	
	@Autowired
	private WorkoutService workoutService;
	
	@Autowired
    private AchievementCheckerService achievementCheckerService;
	
	// создание новой тренировки
	@PostMapping
	public ResponseEntity<?> createWorkout( @PathVariable Long userId, @Valid @RequestBody WorkoutRequest workoutRequest) {
		try {
			Workout workout = workoutService.createWorkout(userId, workoutRequest);
			// Запускаем проверку достижений после создания
            achievementCheckerService.checkAllAchievements(userId);
			return ResponseEntity.status(HttpStatus.CREATED).body(workout);
		} catch(IllegalArgumentException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(Map.of("error", e.getMessage()));
		}
	}
	
	// получение всех тренировок пользователя
	@GetMapping
	public ResponseEntity<?> getUserWorkouts(@PathVariable  Long userId) {
		try {
			List<Workout> workouts = workoutService.getUserWorkouts(userId);
			return ResponseEntity.ok(workouts);
		} catch(IllegalArgumentException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(Map.of("error", e.getMessage()));
		}
	}
	
	// получение тренировки по ID
	@GetMapping("/{workoutId}")
	public ResponseEntity<?> getWorkout(@PathVariable Long userId, @PathVariable Long workoutId) {
	    Optional<Workout> workoutOpt = workoutService.getWorkoutById(workoutId);
	    if (workoutOpt.isPresent() && workoutOpt.get().getUser().getId().equals(userId)) {
	        Workout workout = workoutOpt.get();
	        // Принудительно загружаем упражнения в рамках транзакции (если сессия открыта)
	        // Лучше сделать это в сервисе, но для простоты:
	        workout.getWorkoutExercises().size(); // инициализация ленивой коллекции
	        WorkoutResponseDTO response = new WorkoutResponseDTO(workout);
	        return ResponseEntity.ok(response);
	    } else {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "тренировка не найдена"));
	    }
	}
	
	// обновление тренировки
	@PutMapping("/{workoutId}")
	public ResponseEntity<?> updateWorkout(
			@PathVariable Long userId,
			@PathVariable Long workoutId,
			@Valid @RequestBody WorkoutRequest workoutRequest) {
		try {
			Workout workout = workoutService.updateWorkout(userId, workoutRequest);
			if (!workout.getUser().getId().equals(userId)) {
				return ResponseEntity.status(HttpStatus.FORBIDDEN)
						.body(Map.of("error", "тренировка не принадлежит пользователю"));			
			}
			// Запускаем проверку достижений после обновления
            achievementCheckerService.checkAllAchievements(userId);
			return ResponseEntity.ok(workout);
		} catch(IllegalArgumentException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(Map.of("error", e.getMessage()));
		}
	}
	
	// удаление тренировки
	@DeleteMapping("/{workoutId}")
	public ResponseEntity<?> deleteWorkout(
			@PathVariable Long userId,
			@PathVariable Long workoutId) {
		Optional<Workout> workout = workoutService.getWorkoutById(workoutId);
		if (workout.isPresent() && workout.get().getUser().getId().equals(userId)) {
			boolean deleted = workoutService.deleteWorkout(workoutId);
			if (deleted) {
				return ResponseEntity.ok()
						.body(Map.of("message", "тренировка успешно удалена", "workoutId", workoutId));
			}
		}
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "тренировка не найдена"));
	}
	// отметка тренировки как завершённой
	@PatchMapping("/{workoutId}/complete")
	public ResponseEntity<?> markAsCompleted(
			@PathVariable Long userId,
			@PathVariable Long workoutId) {
		try {
			Workout workout = workoutService.markAsCompleted(workoutId);
			if (!workout.getUser().getId().equals(userId)) {
				return ResponseEntity.status(HttpStatus.FORBIDDEN)
						.body(Map.of("error", "тренировка не принадлежит пользователю"));
			}
			log.info("Тренировка {} отмечена как выполненная, запускаем проверку достижений", workoutId);
			
			// Запускаем проверку достижений после отметки "Выполнено"
            achievementCheckerService.checkAllAchievements(userId);
			return ResponseEntity.ok(workout);
		} catch(IllegalArgumentException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(Map.of("error", e.getMessage()));
		}
	}
	
	// получение предстоящих тренировок
	@GetMapping("/upcoming")
	public ResponseEntity<?> getUpcomingWorkouts(@PathVariable Long userId) {
		try {
			List<Workout> workouts = workoutService.getUpcomingWorkouts(userId);
			return ResponseEntity.ok(workouts);
		} catch(IllegalArgumentException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(Map.of("error", e.getMessage()));
		}
	}
	// получение завершённых тренировок
	@GetMapping("/completed")
	public ResponseEntity<?> getCompletedWorkouts(@PathVariable Long userId) {
		try {
			List<Workout> workouts = workoutService.getCompletedWorkouts(userId);
			return ResponseEntity.ok(workouts);
		} catch(IllegalArgumentException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(Map.of("error", e.getMessage()));
		}
	}
}
