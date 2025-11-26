package com.furnicart.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.furnicart.entity.ProductImage;

public interface ProductImageRepository extends JpaRepository<ProductImage, Long> {
	
	List<ProductImage> findByProductId(Long productId);


}
