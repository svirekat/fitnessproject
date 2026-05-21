package com.example.fitness;

public class WorkoutExerciseDTO {
    private Long id;
    private Long exerciseId;
    private String exerciseName;
    private String exerciseType;
    private Double weightKg;
    private Integer setsCount;
    private Integer repsCount;
    private Integer durationMinutes;
    private Double distanceKm;
    private String notes;
    private Boolean isPersonalRecord;

    public WorkoutExerciseDTO(WorkoutExercise we) {
        this.id = we.getId();
        this.exerciseId = we.getExercise().getId();
        this.exerciseName = we.getExercise().getName();
        this.exerciseType = we.getExercise().getType().name();
        this.weightKg = we.getWeightKg();
        this.setsCount = we.getSetsCount();
        this.repsCount = we.getRepsCount();
        this.durationMinutes = we.getDurationMinutes();
        this.distanceKm = we.getDistanceKm();
        this.notes = we.getNotes();
        this.isPersonalRecord = we.getIsPersonalRecord();
    }

    // геттеры
    public Long getId() { return id; }
    public Long getExerciseId() { return exerciseId; }
    public String getExerciseName() { return exerciseName; }
    public String getExerciseType() { return exerciseType; }
    public Double getWeightKg() { return weightKg; }
    public Integer getSetsCount() { return setsCount; }
    public Integer getRepsCount() { return repsCount; }
    public Integer getDurationMinutes() { return durationMinutes; }
    public Double getDistanceKm() { return distanceKm; }
    public String getNotes() { return notes; }
    public Boolean getIsPersonalRecord() { return isPersonalRecord; }
}