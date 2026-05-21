package com.example.fitness;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;

@Entity
@Table(name = "users")
public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message = "Имя пользователя обязательно")
	@Size(min = 1, max = 20, message = "Имя пользователя должно быть от 1 до 20 символов")
	@Pattern(regexp = "^[a-zA-Z0-9_]+$", message = "Имя пользователя может содержать только буквы, цифры и _")
	@Column(unique = true, nullable = false)
	private String username;
	
	@NotBlank(message = "email обязателен")
	@Email(message = "Некорректный формат email")
	@Column(unique = true, nullable = false)
	private String email;
	
	
	@NotBlank(message = "Пароль обязателен")
	@Size(min = 6, message = "Пароль должен содержать минимум 6 символов")
	@Column(nullable = false)
	private String password; 
	
	private String profileImage;
	
	@Pattern(regexp = "^(Мужской|Женский)?$", message = "Некорректное значение пола")
	private String gender;
	
	@Min(value = 14, message = "Возраст должен быть не менее 14 лет")
	@Max(value = 120, message = "Возраст должен быть не более 120 лет")
	private Integer age;
	
	@Min(value = 100, message = "Рост должен быть не менее 100 см")
	@Max(value = 250, message = "Рост должен быть не более 250 см")
	private Integer height;
	
	@DecimalMin(value = "30.0", message = "Вес должен быть не менее 30 кг")
	@DecimalMax(value = "300.0", message = "Вес должен быть не более 300 кг")
	private Double weight;
	
	@Column(name = "fitness_level")
	private String fitnessLevel;
	
	@Column(name = "created_at", nullable = false, updatable = false)
	private LocalDateTime createdAt;
	
	@Column(name = "updated_at")
	private LocalDateTime updatedAt;
	
	@OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<Workout> workouts = new ArrayList<>();
	
	public User() {
		this.createdAt = LocalDateTime.now();
		this.updatedAt = LocalDateTime.now();
	}
	
	public User(String username, String email, String password) {
		this();
		this.username = username;
		this.email = email;
		this.password = password;
	}
	
	@PreUpdate
	protected void onUpdate() {
		this.updatedAt = LocalDateTime.now();
	}
	
	// добавление тренировки
	public void addWorkout(Workout workout) {
		workouts.add(workout);
		workout.setUser(this);
	}
	
	// удаление тренировки
	public void removeWorkout(Workout workout) {
		workouts.remove(workout);
		workout.setUser(null);
	}
	
	// связь с достижениями пользователя
	@OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<UserAchievement> userAchievements = new ArrayList<>();
	
	// геттеры и сеттеры
	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	
	public String getUsername( ) { return username; }
	public void setUsername(String username) {
		this.username = username;
		this.updatedAt = LocalDateTime.now();
	}
	
	public String getEmail() { return email; }
	public void setEmail(String email) {
		this.email = email;
		this.updatedAt = LocalDateTime.now();
	}
	
	public String getPassword() { return password; }
	public void setPassword(String password) {
		this.password = password;
		this.updatedAt = LocalDateTime.now();
	}
	
	public String getProfileImage() { return profileImage; }
	public void setProfileImage(String profileImage) {
		this.profileImage = profileImage;
		this.updatedAt = LocalDateTime.now();
	}
	
	public String getGender() { return gender; }
	public void setGender(String gender) {
		this.gender = gender;
		this.updatedAt = LocalDateTime.now();
	}
	
	public Integer getAge() { return age; }
	public void setAge(Integer age) {
		this.age = age;
		this.updatedAt = LocalDateTime.now();
	}
	
	public Integer getHeight() { return height; }
	public void setHeight(Integer height) {
		this.height = height;
		this.updatedAt = LocalDateTime.now();
	}
	
	public Double getWeight() { return weight; }
	public void setWeight(Double weight) {
		this.weight = weight;
		this.updatedAt = LocalDateTime.now();
	}
	
	public String getFitnessLevel() { return fitnessLevel; }
	public void setFitnessLevel(String fitnessLevel) {
		this.fitnessLevel = fitnessLevel;
		this.updatedAt = LocalDateTime.now();
	}
	
	public LocalDateTime getCreatedAt() { return createdAt; }
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	
	public LocalDateTime getUpdatedAt() { return updatedAt; }
	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}
	
	public List<UserAchievement> getUserAchievements() { return userAchievements; }
	public void setUserAchievements(List<UserAchievement> userAchievements) { 
		this.userAchievements = userAchievements; }
	
	public void addUserAchievement(UserAchievement userAchievement) {
		userAchievements.add(userAchievement);
		userAchievement.setUser(this);
	}
	
	//private List<Workout> getWorkouts() { return workouts; }
	//public void setWorkouts(List<Workout> workouts) {this.workouts = workouts; }
	
	@Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", age=" + age +
                ", fitnessLevel='" + fitnessLevel + '\'' +
                '}';
    }
}
