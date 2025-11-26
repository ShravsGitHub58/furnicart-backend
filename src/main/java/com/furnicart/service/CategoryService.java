package com.furnicart.service;

import java.util.List;

import com.furnicart.dto.CategoryRequest;
import com.furnicart.dto.CategoryResponse;

public interface CategoryService {
	
    CategoryResponse createCategory(CategoryRequest request);
   


}
