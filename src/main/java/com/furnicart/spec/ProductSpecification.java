package com.furnicart.spec;

import org.springframework.data.jpa.domain.Specification;

import com.furnicart.entity.Product;

public class ProductSpecification {
	
	public static Specification<Product> hasCategory(String category){
		return(root,query,cb)->
		category == null ? null : cb.equal(root.get("category"), category);
	}

	public static Specification<Product> hasBrand(String brand){
		return(root,query,cb)->
		brand == null ? null : cb.equal(root.get("brand"), brand);
	}
	
	public static Specification<Product> minPrice(Double minPrice){
		return(root,query,cb)->
		minPrice == null ? null : cb.equal(root.get("minPrice"),minPrice);
	}
	
	public static Specification<Product> maxPrice(Double maxPrice){
		return(root,query,cb) ->
		maxPrice == null ? null : cb.equal(root.get("maxPrice"), maxPrice);
	}
	
	
	
}