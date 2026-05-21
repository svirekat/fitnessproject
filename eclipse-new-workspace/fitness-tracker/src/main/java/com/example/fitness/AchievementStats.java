package com.example.fitness;

public class AchievementStats {
    private int totalAchievements;
    private int earnedAchievements;
    private double completionRate;
    
    // Геттеры и сеттеры
    public int getTotalAchievements() { return totalAchievements; }
    public void setTotalAchievements(int totalAchievements) { this.totalAchievements = totalAchievements; }
    
    public int getEarnedAchievements() { return earnedAchievements; }
    public void setEarnedAchievements(int earnedAchievements) { this.earnedAchievements = earnedAchievements; }
    
    public double getCompletionRate() { return completionRate; }
    public void setCompletionRate(double completionRate) { this.completionRate = completionRate; }
}