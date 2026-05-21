package com.example.fitness;

import jakarta.validation.constraints.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class WorkoutRequest {

	@NotBlank(message = "название тренировки обязательно")
	@Size(min = 1, max = 100, message = "Название тренировки должно быть от 1 до 100 символов")
	private String title;
	
	@Size(max = 500, message = "Описание не должно превышать 500 символов")
	private String description;
	
	@NotNull(message = "дата и время тренировки обязательны")
	private LocalDateTime workoutDate;
	
	@Size(max = 100, message = "место тренировки не должно превышать 100 символов")
	private String location;
	
	private Boolean isCompleted = false;
	
    private List<WorkoutExerciseRequest> exercises = new ArrayList<>();
	
	// геттеры и сеттеры
	public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public LocalDateTime getWorkoutDate() { return workoutDate; }
    public void setWorkoutDate(LocalDateTime workoutDate) { this.workoutDate = workoutDate; }
    
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    
    public Boolean getIsCompleted() { return isCompleted; }
    public void setIsCompleted(Boolean isCompleted) { this.isCompleted = isCompleted; }
    
    public List<WorkoutExerciseRequest> getExercises() { return exercises; }
    public void setExercises(List<WorkoutExerciseRequest> exercises) { this.exercises = exercises; }
}
