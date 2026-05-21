package com.example.fitness;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;

@Entity
@Table(name = "user_achievements")
public class UserAchievement {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@JsonIgnore
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "user_id", nullable = false)
	private User user;
	
	//@JsonIgnore
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "achievement_id", nullable = false)
	private Achievement achievement;
	
	@Column(name = "progress_value")
	private Integer progressValue = 0;
	
	@Column(name = "is_earned")
	private Boolean isEarned = false;
	
	@Column(name = "earned_at")
	private LocalDateTime earnedAt;
	
	@Column(name = "created_at", nullable = false, updatable = false)
	private LocalDateTime createdAt;
	
	@Column(name = "updated_at", nullable = false)
	private LocalDateTime updatedAt;
	
	public UserAchievement() {}
	
	public UserAchievement(User user, Achievement achievement) {
		this.user = user;
		this.achievement = achievement;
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
	
	// метод для проверки и установки достижения
	public boolean checkAndEarn() {
		if (!isEarned && progressValue >= achievement.getTargetValue()) {
			this.isEarned = true;
			this.earnedAt = LocalDateTime.now();
			return true;
		}
		return false;
	}
	
	 // Геттеры и сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    
    public Achievement getAchievement() { return achievement; }
    public void setAchievement(Achievement achievement) { this.achievement = achievement; }
    
    public Integer getProgressValue() { return progressValue; }
    public void setProgressValue(Integer progressValue) { 
        this.progressValue = progressValue;
        this.updatedAt = LocalDateTime.now();
        this.checkAndEarn();
    }
    
    public Boolean getIsEarned() { return isEarned; }
    public void setIsEarned(Boolean isEarned) { 
        this.isEarned = isEarned;
        if (isEarned && earnedAt == null) {
            this.earnedAt = LocalDateTime.now();
        }
        this.updatedAt = LocalDateTime.now();
    }
    
    public LocalDateTime getEarnedAt() { return earnedAt; }
    public void setEarnedAt(LocalDateTime earnedAt) { this.earnedAt = earnedAt; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
