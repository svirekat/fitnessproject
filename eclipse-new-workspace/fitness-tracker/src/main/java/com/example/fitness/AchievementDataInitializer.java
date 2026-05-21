package com.example.fitness;

import java.util.Arrays;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class AchievementDataInitializer implements CommandLineRunner{
	private static final Logger log = LoggerFactory.getLogger(AchievementDataInitializer.class);
	
	@Autowired
	private AchievementRepository achievementRepository;
	
	@Override
	public void run(String... args) throws Exception {
		if (achievementRepository.count() == 0) {
			createDefaultAchievements();
			log.info("созданы стандартные достижения");
		}
	}
	
	/*private void createDefaultAchievements() {
		List<Achievement> achievements = Arrays.asList(
				new Achievement("первая тренировка", "завершите 1 тренировку", "ТРЕНИРОВКИ", "БРОНЗА", 1),
				new Achievement("10 тренировок", "завершите 10 тренировок", "ТРЕНИРОВКИ", "СЕРЕБРО", 10),
				new Achievement("50 тренировок", "завершите 50 тренировок", "ТРЕНИРОВКИ", "ЗОЛОТО", 50),
				new Achievement("100 тренировок", "завершите 100 тренировок", "ТРЕНИРОВКИ", "АЛМАЗ", 100)
				);
		achievementRepository.saveAll(achievements);
	}*/
	
	private void createDefaultAchievements() {
	    List<Achievement> achievements = Arrays.asList(
	        // ========== ТРЕНИРОВКИ ==========
	        new Achievement("Первая тренировка", "Завершите свою первую тренировку", "ТРЕНИРОВКИ", "БРОНЗА", 1),
	        new Achievement("10 тренировок", "Завершите 10 тренировок", "ТРЕНИРОВКИ", "СЕРЕБРО", 10),
	        new Achievement("50 тренировок", "Завершите 50 тренировок", "ТРЕНИРОВКИ", "ЗОЛОТО", 50),
	        new Achievement("100 тренировок", "Завершите 100 тренировок", "ТРЕНИРОВКИ", "АЛМАЗ", 100),

	        // ========== ДИСТАНЦИЯ ==========
	        new Achievement("5 км", "Суммарная дистанция 5 км", "ДИСТАНЦИЯ", "БРОНЗА", 5),
	        new Achievement("10 км", "Суммарная дистанция 10 км", "ДИСТАНЦИЯ", "СЕРЕБРО", 10),
	        new Achievement("50 км", "Суммарная дистанция 50 км", "ДИСТАНЦИЯ", "ЗОЛОТО", 50),
	        new Achievement("100 км", "Суммарная дистанция 100 км", "ДИСТАНЦИЯ", "АЛМАЗ", 100),

	        // ========== СИЛА (максимальный вес) ==========
	        new Achievement("Жим лёжа 50 кг", "Максимальный вес в жиме лёжа 50 кг", "СИЛА", "БРОНЗА", 50),
	        new Achievement("Жим лёжа 100 кг", "Максимальный вес в жиме лёжа 100 кг", "СИЛА", "СЕРЕБРО", 100),
	        new Achievement("Жим лёжа 150 кг", "Максимальный вес в жиме лёжа 150 кг", "СИЛА", "ЗОЛОТО", 150),

	        new Achievement("Приседания 60 кг", "Максимальный вес в приседаниях 60 кг", "СИЛА", "БРОНЗА", 60),
	        new Achievement("Приседания 120 кг", "Максимальный вес в приседаниях 120 кг", "СИЛА", "СЕРЕБРО", 120),
	        new Achievement("Приседания 180 кг", "Максимальный вес в приседаниях 180 кг", "СИЛА", "ЗОЛОТО", 180),

	        new Achievement("Становая тяга 70 кг", "Максимальный вес в становой тяге 70 кг", "СИЛА", "БРОНЗА", 70),
	        new Achievement("Становая тяга 140 кг", "Максимальный вес в становой тяге 140 кг", "СИЛА", "СЕРЕБРО", 140),
	        new Achievement("Становая тяга 200 кг", "Максимальный вес в становой тяге 200 кг", "СИЛА", "ЗОЛОТО", 200),

	        // ========== ВЫНОСЛИВОСТЬ ==========
	        new Achievement("Планка 1 минута", "Удержание планки 1 минуту", "ВЫНОСЛИВОСТЬ", "БРОНЗА", 1),
	        new Achievement("Планка 2 минуты", "Удержание планки 2 минуты", "ВЫНОСЛИВОСТЬ", "СЕРЕБРО", 2),
	        new Achievement("Планка 5 минут", "Удержание планки 5 минут", "ВЫНОСЛИВОСТЬ", "ЗОЛОТО", 5),
	        new Achievement("Планка 10 минут", "Удержание планки 10 минут", "ВЫНОСЛИВОСТЬ", "АЛМАЗ", 10),

	        new Achievement("Стульчик 1 минута", "Удержание стульчика 1 минуту", "ВЫНОСЛИВОСТЬ", "БРОНЗА", 1),
	        new Achievement("Стульчик 2 минуты", "Удержание стульчика 2 минуты", "ВЫНОСЛИВОСТЬ", "СЕРЕБРО", 2),
	        new Achievement("Стульчик 5 минут", "Удержание стульчика 5 минут", "ВЫНОСЛИВОСТЬ", "ЗОЛОТО", 5)
	    );
	    achievementRepository.saveAll(achievements);
	}
}
