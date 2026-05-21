package com.example.fitness;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class UserProfileUpdateRequest {

	@Size(min = 1, max = 20, message = "Имя пользователя должно быть от 1 до 20 символов")
	@Pattern(regexp = "^[a-zA-Z0-9_]+$", message = "Имя пользователя может содержать только буквы, цифры и _")
	private String username;
	
	@Min(value = 14, message = "Возраст должен быть не менее 14 лет")
	@Max(value = 120, message = "Возраст должен быть не более 120 лет")
	private Integer age;
	
	@Pattern(regexp = "^(Мужской|Женский)?$", message = "Некорректное значение пола")
	private String gender;
	
	@Min(value = 100, message = "Рост должен быть не менее 100 см")
	@Max(value = 250, message = "Рост должен быть не более 250 см")
	private Integer height;
	
	@DecimalMin(value = "30.0", message = "Вес должен быть не менее 30 кг")
	@DecimalMax(value = "300.0", message = "Вес должен быть не более 300 кг")
	private Double weight;
	
	@Pattern(regexp = "^(Новичок|Средний|Продвинутый)?$", message = "Некорректный уровень подготовки")
	private String fitnessLevel;
	
	public UserProfileUpdateRequest() {}
	
	public String getUsername( ) { return username; }
	public void setUsername(String username) { this.username = username; }
	
	public String getGender() { return gender; }
	public void setGender(String gender) { this.gender = gender; }
	
	public Integer getAge() { return age; }
	public void setAge(Integer age) { this.age = age; }
	
	public Integer getHeight() { return height; }
	public void setHeight(Integer height) { this.height = height; }
	
	public Double getWeight() { return weight; }
	public void setWeight(Double weight) { this.weight = weight; }
	
	public String getFitnessLevel() { return fitnessLevel; }
	public void setFitnessLevel(String fitnessLevel) { this.fitnessLevel = fitnessLevel; }
}
