package com.furnicart.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.furnicart.dto.CategoryRequest;
import com.furnicart.dto.CategoryResponse;
import com.furnicart.service.impl.CategoryServiceImpl;

import jakarta.validation.Valid;

public class CategoryController {
	
	@Autowired
	private CategoryServiceImpl categoryServiceImpl;
	
	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping
	public ResponseEntity<CategoryResponse> createCategory(@Valid @RequestBody CategoryRequest request){
		
		CategoryResponse response = categoryServiceImpl.createCategory(request);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
		
		
	}

}
