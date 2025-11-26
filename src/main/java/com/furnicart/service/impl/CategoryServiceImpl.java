package com.furnicart.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.furnicart.dto.CategoryRequest;
import com.furnicart.dto.CategoryResponse;
import com.furnicart.entity.Category;
import com.furnicart.exception.DuplicateResourceException;
import com.furnicart.repository.CategoryRepository;
import com.furnicart.service.CategoryService;

@Service
public class CategoryServiceImpl  implements CategoryService{
	 @Autowired
	    private CategoryRepository categoryRepository;

	@Override
	public CategoryResponse createCategory(CategoryRequest request) {
		// ✅ 1. Check if category already exists	
		if(categoryRepository.findByNameIgnoreCase(request.getName()).isPresent()){
			throw new DuplicateResourceException("Category already exists: " + request.getName());
		}
		 // ✅ 2. Convert DTO → Entity
		Category category = new Category();
		category.setName(request.getName());
		
        // ✅ 3. Save to DB
		Category savedCategory = categoryRepository.save(category);
		// ✅ 4. Convert Entity → Response DTO
        return new CategoryResponse(savedCategory.getId(), savedCategory.getName());
	}

}
