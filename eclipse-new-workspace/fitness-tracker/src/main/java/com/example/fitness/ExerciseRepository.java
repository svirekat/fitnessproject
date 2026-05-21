package com.example.fitness;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ExerciseRepository extends JpaRepository<Exercise, Long> {
    
    // Поиск упражнений по названию (регистронезависимый)
    List<Exercise> findByNameContainingIgnoreCase(String name);
    
    // Поиск упражнений по типу
    List<Exercise> findByType(ExerciseType type);
    
    // Поиск упражнений по группе мышц
    @Query("SELECT e FROM Exercise e WHERE :muscleGroup MEMBER OF e.muscleGroups")
    List<Exercise> findByMuscleGroup(@Param("muscleGroup") MuscleGroup muscleGroup);
    
    // Поиск упражнений по сложности
    List<Exercise> findByDifficultyLessThanEqual(Integer maxDifficulty);
}
