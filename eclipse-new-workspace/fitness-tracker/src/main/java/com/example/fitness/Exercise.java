package com.example.fitness;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "exercises")
public class Exercise {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message = "Название упражнения обязательно")
	@Size(min = 2, max = 50, message = "Название упражнения должно быть от 2 до 50 символов")
	@Column(nullable = false)
	private String name;
	
	@Size(max = 1000, message = "Описание не должно превышать 1000 символов")
	@Column(length = 1000)
	private String description;
	
	@ElementCollection
	@CollectionTable(name = "exercise_muscle_groups", joinColumns = @JoinColumn(name = "exercise_id"))
	@Enumerated(EnumType.STRING)
	@Column(name = "muscle_group")
	@NotEmpty(message = "Упражнение должно задействовать хотя бы 1 группу мышц")
	private List<MuscleGroup> muscleGroups;
	
	@NotNull(message = "Тип упражнения обязателен")
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private ExerciseType type;
	
	@Pattern(regexp = "^(https?://.*\\.(png|jpg|jpeg|gif))&$", message = "Некорректный URL изображения")
	private String imageUrl;
	
	@Min(value = 1, message = "Сложность должна быть от 1 до 5")
	@Max(value = 5, message = "Сложность должна быть от 1 до 5")
	private Integer difficulty;
	
	//конструктор по умолчанию
	public Exercise() {
		this.muscleGroups = new ArrayList<>();
	}
	
	//конструктор с параметрами
	public Exercise(String name, String description, ExerciseType type) {
		this();
		this.name = name;
		this.description = description;
		this.type = type;
	}
	
	//метод для добавления группы мышц
	public void addMuscleGroup(MuscleGroup muscle) {
		if (this.muscleGroups == null) {
			this.muscleGroups = new ArrayList<>();
		}
		if (!this.muscleGroups.contains(muscle)) {
			this.muscleGroups.add(muscle);
		}
	}
	
	public boolean involvesMuscle(MuscleGroup muscle) {
		return muscleGroups != null && muscleGroups.contains(muscle);
	}
	
	//геттеры и сеттеры
	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	
	public String getName() { return name; }
	public void setName(String name) { this.name = name; }
	
	public String getDescription() { return description; }
	public void setDescription(String description) { this.description = description; }
	
	public List<MuscleGroup> getMuscleGroups() { return muscleGroups; }
	public void setMuscleGroups(List<MuscleGroup> muscleGroups) { this.muscleGroups = muscleGroups; }
	
	public ExerciseType getType() { return type; }
	public void setType(ExerciseType type) { this.type = type; }
	
	public Integer getDifficulty() { return difficulty; }
	public void setDifficulty(Integer difficulty) { this.difficulty = difficulty; }
	
	@Override
	public String toString() {
		return "Exercise{" + "id=" + id + ", name=" + name + ", type=" + type 
				+ ", muscleGroups=" + muscleGroups +"}";
	}
}
