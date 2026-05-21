package com.example.fitness;


import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class AchievementService {

	private static final Logger log = LoggerFactory.getLogger(AchievementService.class);
	
	@Autowired
	private AchievementRepository achievementRepository;
	
	@Autowired
	private UserAchievementRepository userAchievementRepository;
	
	@Autowired
	private UserRepository userRepository;
	
	// инициализация достижений для пользователя
	public void initializeUserAchievements(Long userId) {
		User user = userRepository.findById(userId)
				.orElseThrow( () -> new IllegalArgumentException("пользователь с ID " + userId + " не найден"));
		List<Achievement> allAchievements = achievementRepository.findByIsHiddenFalse();
		
		for (Achievement achievement : allAchievements) {
			Optional<UserAchievement> existing = userAchievementRepository
					.findByUserIdAndAchievementId(userId, achievement.getId());
			if (existing.isEmpty()) {
				UserAchievement userAchievement = new UserAchievement(user, achievement);
				userAchievementRepository.save(userAchievement);
			}
		}
		
		log.info("инициализированы достижения для пользователя с ID={}", userId);
	}
	
	// получение всех достижений пользователя с группировкой по категориям
	public AchievementSummary getUserAchievements(Long userId) {
		if (!userRepository.existsById(userId)) {
			throw new IllegalArgumentException("пользователль с ID" + userId + " не найден");
		}
		
		List<UserAchievement> allUserAchievements = userAchievementRepository.findByUserIdWithAchievement(userId);
		List<UserAchievementDTO> allDtos = allUserAchievements.stream()
                .map(UserAchievementDTO::new)
                .collect(Collectors.toList());
		
		AchievementSummary summary = new AchievementSummary();
	    summary.setTotalAchievements(allDtos.size());
	    summary.setEarnedAchievements((int) allDtos.stream().filter(UserAchievementDTO::getIsEarned).count());
		
	    String[] categories = {"ДИСТАНЦИЯ", "ТРЕНИРОВКИ", "СИЛА", "ВЫНОСЛИВОСТЬ"};
        for (String category : categories) {
            List<UserAchievement> categoryAchievements = userAchievementRepository
                    .findByUserIdAndCategoryWithAchievement(userId, category);
            List<UserAchievementDTO> categoryDtos = categoryAchievements.stream()
                    .map(UserAchievementDTO::new)
                    .collect(Collectors.toList());

            CategoryProgress categoryProgress = new CategoryProgress();
            categoryProgress.setCategory(category);
            categoryProgress.setTotal(categoryDtos.size());
            categoryProgress.setEarned((int) categoryDtos.stream().filter(UserAchievementDTO::getIsEarned).count());
            categoryProgress.setAchievements(categoryDtos);
            summary.getCategories().add(categoryProgress);
        }
        return summary;
    }
	
	public List<UserAchievementDTO> getEarnedAchievements(Long userId) {
        List<UserAchievement> earned = userAchievementRepository.findEarnedWithAchievementByUserId(userId);
        return earned.stream().map(UserAchievementDTO::new).collect(Collectors.toList());
    }

    public UserAchievementDTO updateAchievementProgress(Long userId, Long achievementId, Integer progress) {
        UserAchievement userAchievement = userAchievementRepository
                .findByUserIdAndAchievementIdWithAchievement(userId, achievementId)
                .orElseThrow(() -> new IllegalArgumentException("достижение не найдено"));
        userAchievement.setProgressValue(progress);
        UserAchievement saved = userAchievementRepository.save(userAchievement);
        return new UserAchievementDTO(saved);
    }
	
	
	// получение статистики достижений
	public AchievementStats getAchievementStats(Long userId) {
		Long totalEarned = userAchievementRepository.countEarnedAchievementsByUserId(userId);
		List<UserAchievement> allAchievements = userAchievementRepository.findByUserId(userId);
		
		AchievementStats stats = new AchievementStats();
		stats.setTotalAchievements(allAchievements.size());
		stats.setEarnedAchievements(totalEarned != null ? totalEarned.intValue() : 0);
		stats.setCompletionRate(allAchievements.isEmpty() ? 0 : 
			(double) stats.getEarnedAchievements() / stats.getTotalAchievements() * 100);
		return stats;
	}
}
