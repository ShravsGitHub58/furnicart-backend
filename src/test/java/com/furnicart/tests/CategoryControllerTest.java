package com.furnicart.tests;

import org.junit.jupiter.api.Test;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.when;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.furnicart.controller.CategoryController;
import com.furnicart.dto.CategoryRequest;
import com.furnicart.dto.CategoryResponse;
import com.furnicart.service.impl.CategoryServiceImpl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;


import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;



public class CategoryControllerTest {
	
	 @Mock
	private CategoryServiceImpl  categoryServiceImpl;
	  @InjectMocks
	private CategoryController categoryController;
	
	void testCreateCategory_Success() {
		
		CategoryRequest request = new CategoryRequest();
		request.setName("Tables");
		
		CategoryResponse response =new CategoryResponse(1L,"Tables");
		
		when(categoryServiceImpl.createCategory(any(CategoryRequest.class)))
		.thenReturn(response);
		
		ResponseEntity<CategoryResponse>  result = categoryController.createCategory(request);
		
		assertEquals(HttpStatus.CREATED,result.getStatusCode());
		assertEquals("Tables",result.getBody().getName());
		
		
	}

}
