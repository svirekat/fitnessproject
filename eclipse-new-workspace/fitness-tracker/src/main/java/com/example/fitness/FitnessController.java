package com.example.fitness;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/exercises")
public class FitnessController {
    
    @Autowired
    private ExerciseRepository exerciseRepository;
    
    // ВРЕМЕННО убираем @PostConstruct - будем добавлять упражнения вручную
    // @PostConstruct
    // public void initDatabase() {
    //     if (exerciseRepository.count() == 0) {
    //         createSampleExercises().forEach(exerciseRepository::save);
    //         System.out.println("✅ База упражнений инициализирована");
    //     }
    // }
    
    // Получить все упражнения
    @GetMapping("/")
    public List<Exercise> getAllExercises() {
        List<Exercise> exercises = exerciseRepository.findAll();
        
        // Если база пустая, возвращаем тестовые данные
        if (exercises.isEmpty()) {
            return createSampleExercises();
        }
        
        return exercises;
    }
    
    // Фильтрация по группе мышц
    @GetMapping("/muscle/{muscleGroup}")
    public List<Exercise> getExercisesByMuscleGroup(@PathVariable String muscleGroup) {
        try {
            MuscleGroup muscle = MuscleGroup.valueOf(muscleGroup.toUpperCase());
            List<Exercise> exercises = exerciseRepository.findByMuscleGroup(muscle);
            
            // Если в БД нет данных, фильтруем тестовые данные
            if (exercises.isEmpty()) {
                return createSampleExercises().stream()
                        .filter(ex -> ex.involvesMuscle(muscle))
                        .collect(Collectors.toList());
            }
            
            return exercises;
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Неизвестная группа мышц: " + muscleGroup);
        }
    }
    
    // Фильтрация по типу упражнения
    @GetMapping("/type/{exerciseType}")
    public List<Exercise> getExercisesByType(@PathVariable String exerciseType) {
        try {
            ExerciseType type = ExerciseType.valueOf(exerciseType.toUpperCase());
            return exerciseRepository.findByType(type);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Неизвестный тип упражнения: " + exerciseType);
        }
    }
    
    // Создание тестовых упражнений (в памяти)
    private List<Exercise> createSampleExercises() {
        Exercise benchPress = new Exercise("Жим штанги лежа", 
            "Базовое упражнение для развития грудных мышц", ExerciseType.REPS);
        benchPress.addMuscleGroup(MuscleGroup.CHEST);
        benchPress.addMuscleGroup(MuscleGroup.TRICEPS);
        benchPress.setDifficulty(3);
        
        Exercise squat = new Exercise("Приседания со штангой",
            "Фундаментальное упражнение для развития ног", ExerciseType.REPS);
        squat.addMuscleGroup(MuscleGroup.QUADRICEPS);
        squat.addMuscleGroup(MuscleGroup.GLUTES);
        squat.setDifficulty(4);
        
        Exercise pullUp = new Exercise("Подтягивания",
            "Упражнение для развития мышц спины", ExerciseType.REPS);
        pullUp.addMuscleGroup(MuscleGroup.BACK);
        pullUp.addMuscleGroup(MuscleGroup.BICEPS);
        pullUp.setDifficulty(3);
        
        return Arrays.asList(benchPress, squat, pullUp);
    }
    
    // Ручное добавление упражнений в БД (для тестирования)
    @PostMapping("/init")
    public String initExercises() {
        try {
            if (exerciseRepository.count() == 0) {
                createSampleExercises().forEach(exerciseRepository::save);
                return "✅ Упражнения добавлены в базу данных";
            } else {
            	return "ℹ️ В базе уже есть упражнения: " + exerciseRepository.count();
            }
        } catch (Exception e) {
            return "❌ Ошибка при добавлении упражнений: " + e.getMessage();
        }
    }
    
    // Получение всех доступных групп мышц
    @GetMapping("/muscle-groups")
    public List<String> getAllMuscleGroups() {
        return Arrays.stream(MuscleGroup.values())
                .map(Enum::name)
                .collect(Collectors.toList());
    }
    
    @GetMapping("/test")
    public String test() {
    	return "FitnessController работает! Кол-во упражнений в БД" + exerciseRepository.count();
    }
    
    @GetMapping("/{id}")
    public Exercise getExerciseById(@PathVariable Long id) {
    	return exerciseRepository.findById(id).orElse(null);
    }
}