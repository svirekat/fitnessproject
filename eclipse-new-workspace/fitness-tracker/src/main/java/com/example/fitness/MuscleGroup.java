package com.example.fitness;

public enum MuscleGroup {
	CHEST("Грудь"),
	BACK("Спина"),
	SHOULDERS("Плечи"),
	BICEPS("Бицепс"),
	TRICEPS("Трицепс"),
	FOREARMS("Предплечья"),
	TRAPS("Трапеции"),
	LATS("Широчайшие"),
	
	QUADRICEPS("Квадрицепс"),
	HAMSTRINGS("Бицепс бедра"),
	GLUTES("Ягодицы"),
	CALVES("Икры"),
	ADDUCTORS("Приводящие"),
	ABDUCTORS("Отводящие"),
	
	PRESS("Пресс"),
	OBLIQUES("Косые мышцы"),
	LOWER_BACK("Поясница"),
	CARDIO("Кардио"),
	FULL_BODY("Всё тело"),
	CORE("Кор");
	
	private final String displayName;
	
	MuscleGroup(String displayName) {
		this.displayName = displayName;
	}

	public String getDisplayName() {
		return displayName;
	}
}
