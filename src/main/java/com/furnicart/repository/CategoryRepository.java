package com.furnicart.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.furnicart.entity.Category;

public interface CategoryRepository  extends JpaRepository<Category,Long>{
	
	boolean existsByName(String name);

    Category findByName(String name);
    Optional<Category> findByNameIgnoreCase(String name);

}
