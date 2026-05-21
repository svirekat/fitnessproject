package com.example.fitness;

import jakarta.validation.constraints.NotNull;

public class WorkoutExerciseRequest {
    @NotNull
    private Long exerciseId;
    private Double weightKg;
    private Integer setsCount;
    private Integer repsCount;
    private Integer durationMinutes;
    private Double distanceKm;
    private String notes;
    private Boolean isPersonalRecord = false;

    // геттеры и сеттеры (сгенерируйте)
    public Long getExerciseId() { return exerciseId; }
    public void setExerciseId(Long exerciseId) { this.exerciseId = exerciseId; }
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
}