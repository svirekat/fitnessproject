package com.example.fitness;

import java.util.ArrayList;
import java.util.List;

public class AchievementSummary {
	private int totalAchievements;
	private int earnedAchievements;
	private List<CategoryProgress> categories = new ArrayList<>();
	
	 // Геттеры и сеттеры
    public int getTotalAchievements() { return totalAchievements; }
    public void setTotalAchievements(int totalAchievements) { this.totalAchievements = totalAchievements; }
    
    public int getEarnedAchievements() { return earnedAchievements; }
    public void setEarnedAchievements(int earnedAchievements) { this.earnedAchievements = earnedAchievements; }
    
    public List<CategoryProgress> getCategories() { return categories; }
    public void setCategories(List<CategoryProgress> categories) { this.categories = categories; }
}