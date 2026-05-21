package com.example.fitness;

import java.time.LocalDateTime;

public class UserAchievementDTO {
    private Long id;
    private Long achievementId;
    private String achievementTitle;
    private String achievementDescription;
    private String achievementCategory;
    private String achievementType;
    private Integer targetValue;
    private Integer progressValue;
    private Boolean isEarned;
    private LocalDateTime earnedAt;

    public UserAchievementDTO(UserAchievement ua) {
        this.id = ua.getId();
        Achievement a = ua.getAchievement(); // должен быть уже загружен через JOIN FETCH
        this.achievementId = a.getId();
        this.achievementTitle = a.getTitle();
        this.achievementDescription = a.getDescription();
        this.achievementCategory = a.getCategory();
        this.achievementType = a.getType();
        this.targetValue = a.getTargetValue();
        this.progressValue = ua.getProgressValue();
        this.isEarned = ua.getIsEarned();
        this.earnedAt = ua.getEarnedAt();
    }

    // геттеры (обязательны для JSON-сериализации)
    public Long getId() { return id; }
    public Long getAchievementId() { return achievementId; }
    public String getAchievementTitle() { return achievementTitle; }
    public String getAchievementDescription() { return achievementDescription; }
    public String getAchievementCategory() { return achievementCategory; }
    public String getAchievementType() { return achievementType; }
    public Integer getTargetValue() { return targetValue; }
    public Integer getProgressValue() { return progressValue; }
    public Boolean getIsEarned() { return isEarned; }
    public LocalDateTime getEarnedAt() { return earnedAt; }
}