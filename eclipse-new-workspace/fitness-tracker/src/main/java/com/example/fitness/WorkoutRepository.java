package com.example.fitness;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WorkoutRepository extends JpaRepository<Workout, Long> {
	
	// поиск всех тренировок пользователя
	List<Workout> findByUserId(Long userId);
	 
	// поиск завершённных / незавершённых тренировок
	List<Workout> findByUserIdAndIsCompleted(Long userId, Boolean isCompleted);
	
	// поиск тренировок за промежуток времени
	List<Workout> findByUserIdAndWorkoutDateBetween(Long userId, LocalDateTime start, LocalDateTime end);
	
	// поиск предстоящих тренировок
	List<Workout> findByUserIdAndWorkoutDateAfterAndIsCompleted(Long userId, LocalDateTime date, 
			Boolean isCompleted);
}
