package com.example.fitness;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface WorkoutExerciseRepository extends JpaRepository<WorkoutExercise, Long>{

	// поиск всех выполненных упражнений пользователя
	@Query("SELECT we FROM WorkoutExercise we WHERE we.workout.user.id = :userId")
	List<WorkoutExercise> findByUserId(@Param("userId") Long userId);
	
	// поиск выполненных упражнений по типу
	@Query("SELECT we FROM WorkoutExercise we WHERE we.workout.user.id = :userId "
			+ "AND we.exercise.type = :exerciseType")
	List<WorkoutExercise> findByUserIdAndExerciseType(
			@Param("userId") Long userId, @Param("exerciseType") ExerciseType exerciseType);
	
	@Query("SELECT we FROM WorkoutExercise we WHERE we.workout.user.id = :userId "
			+ "AND we.exercise.id = :exerciseId")
	List<WorkoutExercise> findByUserIdAndExerciseId(
			@Param("userId") Long userId, @Param("exerciseId") long exerciseId);
	
	// поиск персональных рекордов пользователя
	@Query("SELECT we FROM WorkoutExercise we WHERE we.workout.user.id = :userId "
			+ "AND we.isPersonalRecord = true")
	List<WorkoutExercise> findPersonalRecordsByUserId(
			@Param("userId") Long userId);
	
	// поиск всех силовых упражнений пользователя
	@Query("SELECT we FROM WorkoutExercise we WHERE we.workout.user.id = :userId "
			+ "AND we.exercise.type = com.example.fitness.ExerciseType.REPS")
	List<WorkoutExercise> findStrengthExercisesByUserId(@Param("userId") Long userId);
	
	// поиск максимального веса по конкретному упражнению
	@Query("SELECT MAX(we.weightKg) FROM WorkoutExercise we WHERE we.workout.user.id = :userId "
			+ "AND we.exercise.id = :exerciseId")
	Optional<Double> findMaxWeightByUserIdAndExerciseId(
			@Param("userId") Long userId, @Param("exerciseId") Long exerciseId);
	
	// поиск упражнения с весом больше указанного
	@Query("SELECT we FROM WorkoutExercise we WHERE we.workout.user.id = :userId "
			+ "AND we.weightKg >= :minWeight")
	List<WorkoutExercise> findByUserIdAndWeightGreaterThanEqual(
			@Param("userId") Long userId, @Param("minWeight") Double minWeight);
	
	// поиск последнего выполнения упражнения
	// @Query(value = "SELECT * FROM workout_exercises we WHERE we.workout_id IN (SELECT id FROM workouts WHERE user_id = :userId) AND we.exercise_id = :exerciseId ORDER BY we.created_at DESC LIMIT 1", nativeQuery = true)
	// Optional<WorkoutExercise> findLatestByUserIdAndExerciseId(@Param("userId") Long userId, @Param("exerciseId") Long exerciseId);
	
	@Query("SELECT we FROM WorkoutExercise we WHERE we.workout.user.id = :userId AND we.exercise.id = :exerciseId ORDER BY we.createdAt DESC")
	List<WorkoutExercise> findLatestByUserIdAndExerciseIdList(@Param("userId") Long userId, @Param("exerciseId") Long exerciseId);
}
