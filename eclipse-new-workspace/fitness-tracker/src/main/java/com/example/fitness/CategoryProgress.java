package com.example.fitness;

import java.util.List;

public class CategoryProgress {
    private String category;
    private int total;
    private int earned;
    private List<UserAchievementDTO> achievements; // теперь DTO

    // геттеры и сеттеры
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public int getTotal() { return total; }
    public void setTotal(int total) { this.total = total; }
    public int getEarned() { return earned; }
    public void setEarned(int earned) { this.earned = earned; }
    public List<UserAchievementDTO> getAchievements() { return achievements; }
    public void setAchievements(List<UserAchievementDTO> achievements) { this.achievements = achievements; }
}