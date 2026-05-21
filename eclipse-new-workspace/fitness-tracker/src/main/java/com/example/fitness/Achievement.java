package com.example.fitness;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "achievements")
public class Achievement {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message = "название достижения обязательно")
	@Size(min = 1, max = 50, message = "название достижения должно быть от 1 до 50 символов")
	@Column(nullable = false, length = 50)
	private String title;
	
	@Size(max = 300, message = "описание не должно превышать 300 символов")
	@Column(length = 300)
	private String description;
	
	@NotBlank(message = "категория достижения обязательна")
	@Pattern(regexp = "^(ДИСТАНЦИЯ|ТРЕНИРОВКИ|СИЛА|ВЫНОСЛИВОСТЬ)$", message = "некорректная категория достижения")
	@Column(nullable = false, length = 50)
	private String category;
	
	@NotBlank(message = "тип достижения обязателен")
	@Pattern(regexp = "^(БРОНЗА|СЕРЕБРО|ЗОЛОТО|АЛМАЗ)$", message = "некорректный тип достижения")
	@Column(nullable = false, length = 20)
	private String type;
	
	@Min(value = 1, message = "целевое значение должно быть положительным")
	@Column(name = "target_value")
	private Integer targetValue;
	
	@Size(max = 200, message = "URL иконки не должен превышать 200 символов")
	@Column(name = "icon_url")
	private String iconUrl;
	
	@Column(name="is_hidden", nullable = false)
	private Boolean isHidden = false;
	
	@Column(name = "created_at", nullable = false, updatable = false)
	private LocalDateTime createdAt;
	
	
	public Achievement() {}
	
	public Achievement(String title, String description, String category, String type, Integer targetValue) {
		this.title = title;
		this.description = description;
		this.category = category;
		this.type = type;
		this.targetValue =targetValue;
	}
	
	@PrePersist
	protected void onCreate() {
		createdAt = LocalDateTime.now();
	}
	
	// Геттеры и сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    
    public Integer getTargetValue() { return targetValue; }
    public void setTargetValue(Integer targetValue) { this.targetValue = targetValue; }
    
    public String getIconUrl() { return iconUrl; }
    public void setIconUrl(String iconUrl) { this.iconUrl = iconUrl; }
    
    public Boolean getIsHidden() { return isHidden; }
    public void setIsHidden(Boolean isHidden) { this.isHidden = isHidden; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    @Override
    public String toString() {
        return "Achievement{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", category='" + category + '\'' +
                ", type='" + type + '\'' +
                ", targetValue=" + targetValue +
                '}';
    }
}
