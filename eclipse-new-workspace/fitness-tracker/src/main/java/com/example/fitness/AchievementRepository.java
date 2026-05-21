package com.example.fitness;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AchievementRepository extends JpaRepository<Achievement, Long>{

	// поиск достижений по категори
	List<Achievement> findByCategory(String category);
	
	// поиск достижений по типу
	List<Achievement> findByType(String type);
	
	// поиск всех видимых достижений
	List<Achievement> findByIsHiddenFalse();
	
	// поис достижений по категории и типу
	List<Achievement> findByCategoryAndType(String category, String type);
	
	// прверка на существование по названию
	boolean existsByTitle(String title);
}
