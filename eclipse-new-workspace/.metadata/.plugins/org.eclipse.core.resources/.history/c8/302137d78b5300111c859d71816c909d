package com.example.fitness;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface UserAchievementRepository extends JpaRepository<UserAchievement, Long>{

	//поиск всех достижений пользователя
	List<UserAchievement> findByUserId(Long userId);
	
	// поиск конкретного достижения пользователя
	Optional<UserAchievement> findByUserIdAndAchievementId(Long userId, Long achievementId);
	
	// поиск полученных достижений пользователя
	List<UserAchievement> findByUserIdAndIsEarnedTrue(Long userId);
	
	// поиск НЕ полученных достижений пользователя
	List<UserAchievement> findByUserIdAndIsEarnedFalse(Long userId);
	
	
	// поиск достижений пользователя по категориям
	@Query("SELECT ua FROM UserAchievement ua WHERE ua.user.id = :userId AND ua.achievement.category = :category")
	List<UserAchievement> findByUserIdAndCategory(@Param("userId") Long userId, @Param("category") String category);
	
	// поиск достижений пользователя по типу
	@Query("SELECT ua FROM UserAchievement ua WHERE ua.user.id = :userId AND ua.achievement.type = :type")
	List<UserAchievement> findByUserIdAndAchievementType
	(@Param("userId") Long userId, @Param("type") String type);
	
	@Query("SELECT ua FROM UserAchievement ua JOIN FETCH ua.achievement WHERE ua.user.id = :userId")
	List<UserAchievement> findByUserIdWithAchievement(@Param("userId") Long userId);
	
	@Query("SELECT ua FROM UserAchievement ua JOIN FETCH ua.achievement WHERE ua.user.id = :userId AND ua.achievement.category = :category")
	List<UserAchievement> findByUserIdAndCategoryWithAchievement(@Param("userId") Long userId, @Param("category") String category);
	
	@Query("SELECT ua FROM UserAchievement ua JOIN FETCH ua.achievement WHERE ua.user.id = :userId AND ua.isEarned = true")
	List<UserAchievement> findEarnedWithAchievementByUserId(@Param("userId") Long userId);
	
	@Query("SELECT ua FROM UserAchievement ua JOIN FETCH ua.achievement WHERE ua.user.id = :userId AND ua.achievement.id = :achievementId")
	Optional<UserAchievement> findByUserIdAndAchievementIdWithAchievement(@Param("userId") Long userId, @Param("achievementId") Long achievementId);
	
	// статистика по достижениям
	@Query("SELECT COUNT(ua) FROM UserAchievement ua WHERE ua.user.id = :userId AND ua.isEarned = true")
	Long countEarnedAchievementsByUserId(@Param("userId") Long userId);
	
	//прогресс по категориям
	@Query("SELECT a.category, COUNT(ua), " + 
			"SUM(CASE WHEN ua.isEarned = true THEN 1 ELSE 0 END) " +
			"FROM UserAchievement ua JOIN ua.achievement a " +
			"WHERE ua.user.id = :userId " +
			"GROUP BY a.category")
	List<Object[]> getAchievementProgressByCategory(@Param("userId") Long userId);
}
