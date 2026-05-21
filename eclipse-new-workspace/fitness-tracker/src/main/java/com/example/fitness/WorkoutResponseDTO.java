package com.example.fitness;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public class WorkoutResponseDTO {
    private Long id;
    private String title;
    private String description;
    private LocalDateTime workoutDate;
    private String location;
    private Boolean isCompleted;
    private List<WorkoutExerciseDTO> exercises;

    public WorkoutResponseDTO(Workout workout) {
        this.id = workout.getId();
        this.title = workout.getTitle();
        this.description = workout.getDescription();
        this.workoutDate = workout.getWorkoutDate();
        this.location = workout.getLocation();
        this.isCompleted = workout.getIsCompleted();
        // Преобразуем WorkoutExercise в DTO без прокси-проблем
        this.exercises = workout.getWorkoutExercises().stream()
                .map(WorkoutExerciseDTO::new)
                .collect(Collectors.toList());
    }

    // геттеры
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public LocalDateTime getWorkoutDate() { return workoutDate; }
    public String getLocation() { return location; }
    public Boolean getIsCompleted() { return isCompleted; }
    public List<WorkoutExerciseDTO> getExercises() { return exercises; }
}