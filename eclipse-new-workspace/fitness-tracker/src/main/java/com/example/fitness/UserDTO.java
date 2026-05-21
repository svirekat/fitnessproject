package com.example.fitness;

import java.time.LocalDateTime;

public class UserDTO {
    private Long id;
    private String username;
    private String email;
    private String profileImage;
    private String gender;
    private Integer age;
    private Integer height;
    private Double weight;
    private String fitnessLevel;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public UserDTO(User user) {
        this.id = user.getId();
        this.username = user.getUsername();
        this.email = user.getEmail();
        this.profileImage = user.getProfileImage();
        this.gender = user.getGender();
        this.age = user.getAge();
        this.height = user.getHeight();
        this.weight = user.getWeight();
        this.fitnessLevel = user.getFitnessLevel();
        this.createdAt = user.getCreatedAt();
        this.updatedAt = user.getUpdatedAt();
    }

    // геттеры (обязательны для сериализации)
    public Long getId() { return id; }
    public String getUsername() { return username; }
    public String getEmail() { return email; }
    public String getProfileImage() { return profileImage; }
    public String getGender() { return gender; }
    public Integer getAge() { return age; }
    public Integer getHeight() { return height; }
    public Double getWeight() { return weight; }
    public String getFitnessLevel() { return fitnessLevel; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
}