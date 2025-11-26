package com.furnicart.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

import com.furnicart.entity.Product;

public interface ProductRepository extends JpaRepository<Product,Long>, JpaSpecificationExecutor<Product> {
	
@Query("SELECT p from Product p where " + 
		"LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
		"Lower(p.description) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
		"LOWER(p.brand) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
	       "LOWER(p.category) LIKE LOWER(CONCAT('%', :keyword, '%'))")
List<Product> searchProducts(String keyword);

@Query("SELECT DISTINCT p.brand FROM Product p")
List<String> findAllBrands();

List<Product> findByBrandIgnoreCase(String brand);

	
}
