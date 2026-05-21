package com.example.fitness;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class AchievementCheckerService {

	private static final Logger log = LoggerFactory.getLogger(AchievementCheckerService.class);
	
	@Autowired
	private UserAchievementRepository userAchievementRepository;
	
	@Autowired
	private WorkoutRepository workoutRepository;
	
	@Autowired
	private WorkoutExerciseRepository workoutExerciseRepository;
	
	@Autowired
	private ExerciseRepository exerciseRepository;
	
	// поиск упражнения по названию
	private Optional<Exercise> findExerciseByName(String name) {
		return exerciseRepository.findAll().stream()
				.filter(ex -> ex.getName().toLowerCase().contains(name.toLowerCase()))
				.findFirst();
				
	}
	
	
	// рассчёт общего тоннажа (вес * подходы * повторения)
	private double calculateTotalVolume(List<WorkoutExercise> exercises) {
		return exercises.stream()
				.mapToDouble(WorkoutExercise::calculateVolume)
				.sum();
	}
	
	// рассчёт общего прогресса в весах
	private double calculateWeightProgress(Long userId) {
		List<WorkoutExercise> strengthExercises = workoutExerciseRepository.findStrengthExercisesByUserId(userId);
		if (strengthExercises.size() < 2) {
			return 0.0;
		}
		double totalProgress = 0.0;
		int exerciseCount = 0;
		
		Map<Long, List<WorkoutExercise>> exercisesByType = strengthExercises.stream()
				.collect(Collectors.groupingBy(we -> we.getExercise().getId()));
		
		for (List<WorkoutExercise> exerciseList : exercisesByType.values()) {
			if (exerciseList.size() >= 2) {
				exerciseList.sort( (e1, e2) -> e1.getCreatedAt().compareTo(e2.getCreatedAt()));
				
				double firstWeight = exerciseList.get(0).getWeightKg() != null ? 
						exerciseList.get(0).getWeightKg() : 0.0;
				double lastWeight = exerciseList.get(exerciseList.size() - 1).getWeightKg() != null ? 
						exerciseList.get(exerciseList.size() - 1).getWeightKg() : 0.0;
				totalProgress += (lastWeight - firstWeight);
				exerciseCount++;
			}
		}
		return exerciseCount > 0 ? totalProgress / exerciseCount : 0.0;
	}
	
	// проверка и обновление всех достижений пользователя
	public void checkAllAchievements(Long userId) {
		log.info("=== checkAllAchievements вызван для userId={} ===", userId);
		List<UserAchievement> userAchievements = userAchievementRepository.findByUserIdWithAchievement(userId);
		log.info("Найдено достижений: {}", userAchievements.size());
		for (UserAchievement userAchievement : userAchievements) {
	        if (!userAchievement.getIsEarned()) {
	        	log.info("Проверяем достижение: {}", userAchievement.getAchievement().getTitle());
	            checkSpecificAchievement(userId, userAchievement);
	        }
	    }
		log.info("=== Проверка завершена ===");
	}
	
	
	// проверка конкретного достижения
	private void checkSpecificAchievement(Long userId, UserAchievement userAchievement) {
		Achievement achievement = userAchievement.getAchievement();
		String category = achievement.getCategory();
		
		switch(category) {
		case "ДИСТАНЦИЯ":
			checkDistanceAchievements(userId, userAchievement);
			break;
		case "ТРЕНИРОВКИ":
			checkWorkoutAchievements(userId, userAchievement);
			break;
		case "СИЛА":
			checkStrengthAchievements(userId, userAchievement);
			break;
		case "ВЫНОСЛИВОСТЬ":
			checkEnduranceAchievements(userId, userAchievement);
		}
	}
	
	private void checkWorkoutAchievements(Long userId, UserAchievement userAchievement) {
		Achievement achievement = userAchievement.getAchievement();
		String title = achievement.getTitle();
		
		List<Workout> workouts = workoutRepository.findByUserId(userId);
		long totalWorkouts = workouts.size();
		long completedWorkouts = workouts.stream().filter(Workout::getIsCompleted).count();
		
		if (title.contains("1 тренировку") && totalWorkouts >= 1) {
			userAchievement.setProgressValue(1);
		} else if (title.contains("10 тренировок") && totalWorkouts >= 10) {
			userAchievement.setProgressValue((int) completedWorkouts);
		} else if (title.contains("50 тренировок") && totalWorkouts >= 50) {
			userAchievement.setProgressValue((int) completedWorkouts);
		} else if (title.contains("100 тренировок") && totalWorkouts >= 100) {
			userAchievement.setProgressValue((int) completedWorkouts);
		}
		userAchievementRepository.save(userAchievement);
	}
	
	private void checkDistanceAchievements(Long userId, UserAchievement userAchievement) {
		Achievement achievement = userAchievement.getAchievement();
		String title = achievement.getTitle();
		
		List<WorkoutExercise> distanceExercises = workoutExerciseRepository
				.findByUserIdAndExerciseType(userId, ExerciseType.DISTANCE );
		
		Optional<Exercise> running = findExerciseByName("Бег");
		Optional<Exercise> cycling = findExerciseByName("Велосипед");
		Optional<Exercise> swimming = findExerciseByName("Плавание");
		
		double totalDistance =  distanceExercises.stream()
				.mapToDouble(we -> we.getDistanceKm() != null ? we.getDistanceKm() : 0.0)
				.sum();
		
		double runningDistance = running.flatMap(ex -> {
		    List<WorkoutExercise> exercises = workoutExerciseRepository
		    		.findByUserIdAndExerciseId(userId, ex.getId());
		    return Optional.ofNullable(exercises)
		                   .filter(list -> !list.isEmpty()); 
		})
		.map(list -> list.stream().mapToDouble(we -> we.getDistanceKm() != null ? we.getDistanceKm() : 0.0).sum())
		.orElse(0.0);
		
		
		double cyclingDistance = cycling.flatMap(ex -> {
		    List<WorkoutExercise> exercises = workoutExerciseRepository.findByUserIdAndExerciseId(userId, ex.getId());
		    return Optional.ofNullable(exercises)
		                   .filter(list -> !list.isEmpty());
		})
		.map(list -> list.stream().mapToDouble(we -> we.getDistanceKm() != null ? we.getDistanceKm() : 0.0).sum())
		.orElse(0.0);
		
		
		double swimmingDistance = swimming.flatMap(ex -> {
		    List<WorkoutExercise> exercises = workoutExerciseRepository.findByUserIdAndExerciseId(userId, ex.getId());
		    return Optional.ofNullable(exercises)
		                   .filter(list -> !list.isEmpty());
		})
		.map(list -> list.stream().mapToDouble(we -> we.getDistanceKm() != null ? we.getDistanceKm() : 0.0).sum())
		.orElse(0.0);
		
		
		
		if (title.contains("5 км") && totalDistance >= 5) {
			userAchievement.setProgressValue( (int) totalDistance);
		}
		if (title.contains("10 км") && totalDistance >= 10) {
			userAchievement.setProgressValue( (int) totalDistance);
		}
		if (title.contains("50 км") && totalDistance >= 50) {
			userAchievement.setProgressValue( (int) totalDistance);
		}
		if (title.contains("100 км") && totalDistance >= 100) {
			userAchievement.setProgressValue( (int) totalDistance);
		}
		if (title.contains("500 км") && totalDistance >= 500) {
			userAchievement.setProgressValue( (int) totalDistance);
		}
		
		if (title.contains("бег: 5 км") && runningDistance >= 5) {
			userAchievement.setProgressValue( (int) runningDistance);
		}
		if (title.contains("бег: 20 км") && runningDistance >= 20) {
			userAchievement.setProgressValue( (int) runningDistance);
		}
		
		if (title.contains("плавание: 10 км") && swimmingDistance >= 10) {
			userAchievement.setProgressValue( (int) swimmingDistance);
		}
		if (title.contains("плавание: 20 км") && swimmingDistance >= 20) {
			userAchievement.setProgressValue( (int) swimmingDistance);
		}
		
		if (title.contains("проедьте на велосипеде 10 км") && cyclingDistance >= 10) {
			userAchievement.setProgressValue( (int) cyclingDistance);
		}
		if (title.contains("проедьте на велосипеде 20 км") && cyclingDistance >= 20) {
			userAchievement.setProgressValue( (int) cyclingDistance);
		}
		
		userAchievementRepository.save(userAchievement);
	}
	
	
	private void checkStrengthAchievements(Long userId, UserAchievement userAchievement) {
		Achievement achievement = userAchievement.getAchievement();
		String title = achievement.getTitle();
		
		List<WorkoutExercise> repsExercises = workoutExerciseRepository
				.findByUserIdAndExerciseType(userId, ExerciseType.REPS );
		List<WorkoutExercise> personalRecords = workoutExerciseRepository
				.findPersonalRecordsByUserId(userId);
		
		Optional<Exercise> benchPress = findExerciseByName("Жим лёжа");
		Optional<Exercise> squat = findExerciseByName("Приседания");
		Optional<Exercise> deadlift = findExerciseByName("Становая тяга");
		Optional<Exercise> pullups = findExerciseByName("Подтягивания");
		Optional<Exercise> pushups = findExerciseByName("Отжимания");
		
		// макс. вес для жима лёжа
		double maxBenchPress = benchPress.flatMap(
				ex -> workoutExerciseRepository.findMaxWeightByUserIdAndExerciseId(userId, ex.getId()))
				.orElse(0.0);
		 
		// макс. вес для приседания
		double maxSquat = squat.flatMap(
				ex -> workoutExerciseRepository.findMaxWeightByUserIdAndExerciseId(userId, ex.getId()))
				.orElse(0.0);
				
		// макс. вес для становой тяги
		double maxDeadlift = deadlift.flatMap(
				ex -> workoutExerciseRepository.findMaxWeightByUserIdAndExerciseId(userId, ex.getId()))
				.orElse(0.0);
		
		// макс. вес для подтягивания
		double maxPullups = pullups.flatMap(
				ex -> workoutExerciseRepository.findMaxWeightByUserIdAndExerciseId(userId, ex.getId()))
				.orElse(0.0);
		
		// макс. вес для отжимания
		double maxPushups = pushups.flatMap(
				ex -> workoutExerciseRepository.findMaxWeightByUserIdAndExerciseId(userId, ex.getId()))
				.orElse(0.0);
		
		
		if (title.contains("первое силовое упражнение") && !repsExercises.isEmpty()) {
			userAchievement.setProgressValue(1);
		}
		else if (title.contains("жим лёжа 50 кг") && maxBenchPress >= 50) {
			userAchievement.setProgressValue( (int) maxBenchPress);
		} else if (title.contains("жим лёжа 100 кг") && maxBenchPress >= 100) {
			userAchievement.setProgressValue( (int) maxBenchPress);
		} else if (title.contains("жим лёжа 150 кг") && maxBenchPress >= 150) {
			userAchievement.setProgressValue( (int) maxBenchPress);
		}
		 else if (title.contains("приседания с 60 кг") && maxSquat >= 60) {
			userAchievement.setProgressValue( (int) maxSquat);
		} else if (title.contains("приседания с 120 кг") && maxSquat >= 120) {
			userAchievement.setProgressValue( (int) maxSquat);
		} else if (title.contains("приседания с 180 кг") && maxSquat >= 180) {
			userAchievement.setProgressValue( (int) maxSquat);
		} 
		else if (title.contains("становая тяга 70 кг") && maxDeadlift >= 70) {
			userAchievement.setProgressValue( (int) maxDeadlift);
		} else if (title.contains("становая тяга 140 кг") && maxDeadlift >= 140) {
			userAchievement.setProgressValue( (int) maxDeadlift);
		} else if (title.contains("становая тяга 200 кг") && maxDeadlift >= 200) {
			userAchievement.setProgressValue( (int) maxDeadlift);
		}
		else if(title.contains("тоннаж 100 кг")) {
			double totalVolume = calculateTotalVolume(repsExercises);
			if (totalVolume >= 100) {
				userAchievement.setProgressValue( (int) totalVolume);
			}
		}
		else if (title.contains("10 подтягиваний") && maxPullups >= 10) {
			userAchievement.setProgressValue( (int) maxPullups);
		} else if (title.contains("20 подтягиваний") && maxPullups >= 20) {
			userAchievement.setProgressValue( (int) maxPullups);
		} else if (title.contains("10 отжиманий") && maxPushups >= 10) {
			userAchievement.setProgressValue( (int) maxPushups);
		} else if (title.contains("20 отжиманий") && maxPushups >= 20) {
			userAchievement.setProgressValue( (int) maxPushups);
		}		
		else if (title.contains("прогресс 20 кг")) {
			double progress = calculateWeightProgress(userId);
			if (progress >= 20) {
				userAchievement.setProgressValue( (int) progress);
			}
		}
		else if (title.contains("5 рекордов") && personalRecords.size() >= 5) {
			userAchievement.setProgressValue( personalRecords.size() );
		} else if (title.contains("10 рекордов") && personalRecords.size() >= 10) {
			userAchievement.setProgressValue( personalRecords.size() );
		} else if (title.contains("25 рекордов") && personalRecords.size() >= 25) {
			userAchievement.setProgressValue( personalRecords.size() );
		}
		
		userAchievementRepository.save(userAchievement);
	}
	
	
	public void checkEnduranceAchievements(Long userId, UserAchievement userAchievement) {
		
		
		Achievement achievement = userAchievement.getAchievement();
		String title = achievement.getTitle();
		
		Optional<Exercise> plank = findExerciseByName("Планка");
		Optional<Exercise> wallSit = findExerciseByName("Стульчик");
		
		int maxPlankTime = plank
			    .flatMap(ex -> workoutExerciseRepository.findLatestByUserIdAndExerciseIdList(userId, ex.getId()).stream().findFirst())
			    .map(WorkoutExercise::getDurationMinutes)
			    .orElse(0);
		
		int maxWallSitTime = wallSit
				.flatMap(ex -> workoutExerciseRepository.findLatestByUserIdAndExerciseIdList(userId, ex.getId()).stream().findFirst())
			    .map(WorkoutExercise::getDurationMinutes)
			    .orElse(0);
		
		
		log.info("Endurance check: userId={}, title={}, maxPlank={}, maxWall={}", userId, title, maxPlankTime, maxWallSitTime);
		
		if (title.contains("Планка: 1 минута") && maxPlankTime >= 1) {
			userAchievement.setProgressValue(maxPlankTime);
		} else if (title.contains("Планка: 2 минуты") && maxPlankTime >= 2) {
			userAchievement.setProgressValue(maxPlankTime);
		} else if (title.contains("Планка: 5 минут") && maxPlankTime >= 5) {
			userAchievement.setProgressValue(maxPlankTime);
		} else if (title.contains("Планка: 10 минут") && maxPlankTime >= 10) {
			userAchievement.setProgressValue(maxPlankTime);
		} else if (title.contains("Стульчик: 1 минута") && maxWallSitTime >= 1) {
			userAchievement.setProgressValue(maxWallSitTime);
		} else if (title.contains("Стульчик: 2 минуты") && maxWallSitTime >= 2) {
			userAchievement.setProgressValue(maxWallSitTime);
		} else if (title.contains("Стульчик: 5 минут") && maxWallSitTime >= 5) {
			userAchievement.setProgressValue(maxWallSitTime);
		}
		
		userAchievementRepository.save(userAchievement);
	}
	
	
	@Async
	public void checkAchievementsAfterWorkout(Long userId) {
		try {
			Thread.sleep(1000);
			checkAllAchievements(userId);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}
}
