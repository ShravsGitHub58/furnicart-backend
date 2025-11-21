package com.furnicart.product;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")

public class ProductController {
	
	
	 @PreAuthorize("hasRole('ADMIN')")
	 @PostMapping
	 public String createProduct() {
	        return "Product created successfully!";
	    }
	 
	  @PreAuthorize("hasAnyRole('ADMIN', 'CUSTOMER')")
	    @GetMapping
	    public String getProducts() {
	        return "Products list";
	    }
	  

	    @PreAuthorize("hasRole('ADMIN')")
	    @DeleteMapping("/{id}")
	    public String deleteProduct(@PathVariable Long id) {
	        return "Product deleted";
	    }

}
