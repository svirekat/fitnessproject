package com.example.fitness;

import java.time.LocalDateTime;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "workouts")
public class Workout {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message = "Название тренировки обязательно")
	@Size(min = 1, max = 100, message = "Название тренировки должно быть от 1 до 100 символов")
	@Column(nullable = false, length = 100)
	private String title;
	
	@Size(max = 500, message = "Описание не должно превышать 500 символов")
	@Column(length = 500)
	private String description;
	
	@NotNull(message = "дата и время тренировки обязательны")
	@Column(name = "workout_date", nullable = false)
	private LocalDateTime workoutDate;
	
	@Size(max = 100, message = "место тренировки не должно превышать 100 символов")
	private String location;
	
	@Column(name = "is_completed", nullable = false)
	private Boolean isCompleted = false;
	
	@Column(name = "created_at", nullable = false, updatable = false)
	private LocalDateTime createdAt;
	
	@Column(name = "updated_at", nullable = false)
	private LocalDateTime updatedAt;
	
	@JsonIgnore
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "uer_id", nullable = false)
	private User user;
	
	@JsonIgnore
	@OneToMany(mappedBy = "workout", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<WorkoutExercise> workoutExercises = new ArrayList<>();
	
	public Workout() {}
	
	public Workout(String title, LocalDateTime workoutDate, User user) {
		this.title=title;
		this.workoutDate= workoutDate;
		this.user=user;
	}
	
	@PrePersist
	protected void onCreate() {
		createdAt = LocalDateTime.now();
		updatedAt = LocalDateTime.now();
	}
	
	@PreUpdate
	protected void onUpdate() {
		updatedAt = LocalDateTime.now();
	}
	
	// добавление упражнения в тренировку
	public void addWorkoutExercise(WorkoutExercise workoutExercise) {
		workoutExercises.add(workoutExercise);
		workoutExercise.setWorkout(this);
	}
	
	// геттеры и сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public LocalDateTime getWorkoutDate() { return workoutDate; }
    public void setWorkoutDate(LocalDateTime workoutDate) { this.workoutDate = workoutDate; }
    
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    
    public Boolean getIsCompleted() { return isCompleted; }
    public void setIsCompleted(Boolean isCompleted) { 
        this.isCompleted = isCompleted;
        this.updatedAt = LocalDateTime.now();
    }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    
    public List<WorkoutExercise> getWorkoutExercises() { return workoutExercises; }
    public void setWorkoutExercises(List<WorkoutExercise> workoutExercises) {
    	this.workoutExercises = workoutExercises;
    }
    
    @Override
    public String toString() {
        return "Workout{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", workoutDate=" + workoutDate +
                ", isCompleted=" + isCompleted +
                '}';
    }
}
