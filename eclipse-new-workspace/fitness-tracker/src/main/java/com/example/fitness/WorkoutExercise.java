package com.example.fitness;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "workout_exercises")
public class WorkoutExercise {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    // Связь со справочником упражнений
    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "exercise_id", nullable = false)
    private Exercise exercise;
    
    // Вес в кг
    @DecimalMin(value = "0.0", message = "Вес не может быть отрицательным")
    @Column(name = "weight_kg")
    private Double weightKg;
    
    // Количество подходов
    @Min(value = 1, message = "Количество подходов должно быть не менее 1")
    @Column(name = "sets_count")
    private Integer setsCount;
    
    // Количество повторений в подходе
    @Min(value = 1, message = "Количество повторений должно быть не менее 1")
    @Column(name = "reps_count")
    private Integer repsCount;
    
    // Дополнительные параметры
    @Column(name = "duration_minutes")
    private Integer durationMinutes; // для кардио
    
    @Column(name = "distance_km")
    private Double distanceKm; // для кардио
    
    @Size(max = 500, message = "Примечания не должны превышать 500 символов")
    private String notes;
    
    @Column(name = "is_personal_record", nullable = false)
    private Boolean isPersonalRecord = false;
    
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    // Связь с тренировкой
    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "workout_id", nullable = false)
    private Workout workout;
    
    // Конструкторы
    public WorkoutExercise() {}
    
    public WorkoutExercise(Exercise exercise, Workout workout) {
        this.exercise = exercise;
        this.workout = workout;
    }
    
    public WorkoutExercise(Exercise exercise, Double weightKg, Integer setsCount, Integer repsCount, Workout workout) {
        this.exercise = exercise;
        this.weightKg = weightKg;
        this.setsCount = setsCount;
        this.repsCount = repsCount;
        this.workout = workout;
    }
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
    
    // Геттеры и сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Exercise getExercise() { return exercise; }
    public void setExercise(Exercise exercise) { this.exercise = exercise; }
    
    public Double getWeightKg() { return weightKg; }
    public void setWeightKg(Double weightKg) { this.weightKg = weightKg; }
    
    public Integer getSetsCount() { return setsCount; }
    public void setSetsCount(Integer setsCount) { this.setsCount = setsCount; }
    
    public Integer getRepsCount() { return repsCount; }
    public void setRepsCount(Integer repsCount) { this.repsCount = repsCount; }
    
    public Integer getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(Integer durationMinutes) { this.durationMinutes = durationMinutes; }
    
    public Double getDistanceKm() { return distanceKm; }
    public void setDistanceKm(Double distanceKm) { this.distanceKm = distanceKm; }
    
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
    
    public Boolean getIsPersonalRecord() { return isPersonalRecord; }
    public void setIsPersonalRecord(Boolean isPersonalRecord) { this.isPersonalRecord = isPersonalRecord; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public Workout getWorkout() { return workout; }
    public void setWorkout(Workout workout) { this.workout = workout; }
    
    // Вспомогательные методы
    
    public boolean isRepsExercise() {
        return exercise != null && exercise.getType() == ExerciseType.REPS;
    }
    
    public boolean isTimeExercise() {
        return exercise != null && exercise.getType() == ExerciseType.TIME;
    }
    
    public boolean isDistanceExercise() {
        return exercise != null && exercise.getType() == ExerciseType.DISTANCE;
    }
    
    public Double calculateVolume() {
    	if (isRepsExercise() && weightKg != null && setsCount != null && repsCount != null)
    		return weightKg * setsCount * repsCount;
    	return 0.0;
    }
    
    public Double getPerformanceValue() {
    	if (isRepsExercise()) {
    		return weightKg != null ? weightKg : 0.0;
    	} else if (isTimeExercise()) {
    		return durationMinutes != null ? durationMinutes.doubleValue() : 0.0;
    	} else if (isDistanceExercise()) {
    		return distanceKm != null ? distanceKm : 0.0;
    	}
    	return 0.0;
    }
    
    @Override
    public String toString() {
    	String performance = "";
    	if (isRepsExercise()) {
    		performance = String.format("%s x %s x %s кг", setsCount, repsCount, weightKg);
    	} else if (isTimeExercise()) {
    		performance = durationMinutes + " мин";
    	} else if (isDistanceExercise()) {
    		performance = distanceKm + " км";
    	}
    		
        return "WorkoutExercise{" +
                "id=" + id +
                ", exercise=" + (exercise != null ? exercise.getName() : "null") +
                ", performance=" + performance +
                ", isPersonalRecord=" + isPersonalRecord +
                '}';
    }
}