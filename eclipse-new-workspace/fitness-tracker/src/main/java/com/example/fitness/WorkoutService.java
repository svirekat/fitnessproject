package com.example.fitness;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class WorkoutService {
	private static final Logger log  = LoggerFactory.getLogger(WorkoutService.class);
	
	@Autowired
	private WorkoutRepository workoutRepository;
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private AchievementCheckerService achievementCheckerService;
	
	@Autowired
	private ExerciseRepository exerciseRepository;

	@Autowired
	private WorkoutExerciseRepository workoutExerciseRepository;
	
	
	/*public Workout createWorkout(Long userId, WorkoutRequest workoutRequest) {
		User user = userRepository.findById(userId)
				.orElseThrow( () -> new IllegalArgumentException("Пользователь с ID " + userId + " не найден"));
		
		Workout workout = new Workout();
		workout.setTitle(workoutRequest.getTitle());
		workout.setWorkoutDate(workoutRequest.getWorkoutDate());
		workout.setLocation(workoutRequest.getLocation());
		workout.setIsCompleted(workoutRequest.getIsCompleted());
		workout.setUser(user);
		
		Workout savedWorkout = workoutRepository.save(workout);
		log.info("тренировка создана: ID={}, Название={}, Пользователь={}",
				savedWorkout.getId(), savedWorkout.getTitle(), user.getUsername());
		return savedWorkout;
	}*/
	
	public Workout createWorkout(Long userId, WorkoutRequest workoutRequest) {
	    User user = userRepository.findById(userId)
	            .orElseThrow(() -> new IllegalArgumentException("Пользователь с ID " + userId + " не найден"));

	    Workout workout = new Workout();
	    workout.setTitle(workoutRequest.getTitle());
	    workout.setDescription(workoutRequest.getDescription()); // добавьте, если есть
	    workout.setWorkoutDate(workoutRequest.getWorkoutDate());
	    workout.setLocation(workoutRequest.getLocation());
	    workout.setIsCompleted(workoutRequest.getIsCompleted() != null ? workoutRequest.getIsCompleted() : false);
	    workout.setUser(user);

	    Workout savedWorkout = workoutRepository.save(workout);

	    // Добавляем упражнения, если они есть в запросе
	    if (workoutRequest.getExercises() != null) {
	        for (WorkoutExerciseRequest exReq : workoutRequest.getExercises()) {
	            Exercise exercise = exerciseRepository.findById(exReq.getExerciseId())
	                    .orElseThrow(() -> new IllegalArgumentException("Упражнение с ID " + exReq.getExerciseId() + " не найдено"));
	            WorkoutExercise we = new WorkoutExercise(exercise, savedWorkout);
	            we.setWeightKg(exReq.getWeightKg());
	            we.setSetsCount(exReq.getSetsCount());
	            we.setRepsCount(exReq.getRepsCount());
	            we.setDurationMinutes(exReq.getDurationMinutes());
	            we.setDistanceKm(exReq.getDistanceKm());
	            we.setNotes(exReq.getNotes());
	            we.setIsPersonalRecord(exReq.getIsPersonalRecord() != null ? exReq.getIsPersonalRecord() : false);
	            workoutExerciseRepository.save(we);
	        }
	    }

	    log.info("тренировка создана: ID={}, Название={}, Пользователь={}",
	            savedWorkout.getId(), savedWorkout.getTitle(), user.getUsername());
	    return savedWorkout;
	}
	
	public List<Workout> getUserWorkouts(Long userId) {
		if (!userRepository.existsById(userId)) {
			throw new IllegalArgumentException("Пользователь с ID " + userId + " не найден");
		}
		return workoutRepository.findByUserId(userId);
	}
	
	public Optional<Workout> getWorkoutById(Long workoutId) {
		return workoutRepository.findById(workoutId);
	}
	
	/*public Workout updateWorkout(Long workoutId, WorkoutRequest workoutRequest) {
		Workout workout = workoutRepository.findById(workoutId)
				.orElseThrow( () -> new IllegalArgumentException("тренировка с ID " + workoutId + " не найдена"));
		workout.setTitle(workoutRequest.getTitle());
		workout.setDescription(workoutRequest.getDescription());
		workout.setLocation(workoutRequest.getLocation());
		workout.setIsCompleted(workoutRequest.getIsCompleted());
		
		Workout updatedWorkout = workoutRepository.save(workout);
		log.info("тренировка обновлена: ID={}, название={}", updatedWorkout.getId(), updatedWorkout.getTitle());
		
		return updatedWorkout;
	}*/
	
	public Workout updateWorkout(Long workoutId, WorkoutRequest workoutRequest) {
	    Workout workout = workoutRepository.findById(workoutId)
	            .orElseThrow(() -> new IllegalArgumentException("тренировка с ID " + workoutId + " не найдена"));

	    // Обновляем основные поля
	    workout.setTitle(workoutRequest.getTitle());
	    workout.setDescription(workoutRequest.getDescription());
	    workout.setLocation(workoutRequest.getLocation());
	    workout.setIsCompleted(workoutRequest.getIsCompleted());

	    // Удаляем старые упражнения
	    workoutExerciseRepository.deleteAll(workout.getWorkoutExercises());
	    workout.getWorkoutExercises().clear();

	    // Добавляем новые упражнения, если есть
	    if (workoutRequest.getExercises() != null) {
	        for (WorkoutExerciseRequest exReq : workoutRequest.getExercises()) {
	            Exercise exercise = exerciseRepository.findById(exReq.getExerciseId())
	                    .orElseThrow(() -> new IllegalArgumentException("Упражнение с ID " + exReq.getExerciseId() + " не найдено"));
	            WorkoutExercise we = new WorkoutExercise(exercise, workout);
	            we.setWeightKg(exReq.getWeightKg());
	            we.setSetsCount(exReq.getSetsCount());
	            we.setRepsCount(exReq.getRepsCount());
	            we.setDurationMinutes(exReq.getDurationMinutes());
	            we.setDistanceKm(exReq.getDistanceKm());
	            we.setNotes(exReq.getNotes());
	            we.setIsPersonalRecord(exReq.getIsPersonalRecord() != null ? exReq.getIsPersonalRecord() : false);
	            workoutExerciseRepository.save(we);
	        }
	    }

	    Workout updatedWorkout = workoutRepository.save(workout);
	    log.info("тренировка обновлена: ID={}, название={}", updatedWorkout.getId(), updatedWorkout.getTitle());
	    return updatedWorkout;
	}
	
	public boolean deleteWorkout(Long workoutId) {
		Optional<Workout> workout = workoutRepository.findById(workoutId);
		if (workout.isPresent()) {
			workoutRepository.deleteById(workoutId);
			log.info("тренировка удалена: ID={}, название={}", workoutId, workout.get().getTitle());
			return true;
		}
		log.warn("попытка удаленич несуществующей тренировки: ID={}", workoutId);
		return false;
	}
	
	// отметить тренировку как завершённую
	public Workout markAsCompleted(Long workoutId) {
		Workout workout = workoutRepository.findById(workoutId)
				.orElseThrow(() -> new IllegalArgumentException("тренировка с ID " + workoutId + " не найдена"));
		workout.setIsCompleted(true);
		Workout updatedWorkout = workoutRepository.save(workout);
		log.info("тренировка отмечена как завершённая: ID={}, название={}", workoutId, workout.getTitle());
		return updatedWorkout;
	}
	
	// отметить тренировку как завершённую с проверкой достижений
	public Workout markAsCompletedWithAchievements(Long workoutId) {
		Workout workout = workoutRepository.findById(workoutId)
				.orElseThrow(() -> new IllegalArgumentException("тренировка с ID " + workoutId + " не найдена"));
		workout.setIsCompleted(true);
		Workout updatedWorkout = workoutRepository.save(workout);
		
		achievementCheckerService.checkAchievementsAfterWorkout(workout.getUser().getId());
		
		log.info("тренировка отмечена как завершённая: ID={}, название={}", workoutId, workout.getTitle());
		return updatedWorkout;
	}
	
	public List<Workout> getUpcomingWorkouts(Long userId) {
		LocalDateTime now = LocalDateTime.now();
		return workoutRepository.findByUserIdAndWorkoutDateAfterAndIsCompleted(userId, now, false);
	}
	
	public List<Workout> getCompletedWorkouts(Long userId) {
		return workoutRepository.findByUserIdAndIsCompleted(userId, true);
	}
	
}
