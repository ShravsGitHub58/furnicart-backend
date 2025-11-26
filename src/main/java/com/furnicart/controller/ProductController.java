package com.furnicart.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.furnicart.dto.ProductImageResponse;
import com.furnicart.dto.ProductRequest;
import com.furnicart.dto.ProductResponse;
import com.furnicart.service.ProductService;
import com.furnicart.service.impl.ImageUploadService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/products")
@Validated
public class ProductController {
	
	@Autowired
	 private ProductService productService;
	
	@Autowired
	private ImageUploadService imageUploadService;
	
	// CREATE PRODUCT - ADMIN ONLY
	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping
	public ProductResponse createProduct(@Valid @RequestBody ProductRequest request) {
		return productService.createProduct(request);
	}
	
	@PostMapping("/bulk")
	@PreAuthorize("hasRole('ADMIN')")
	public List<ProductResponse> createMultipleProducts(
	        @RequestBody @Valid List<ProductRequest> productRequests) {
	    return productService.createMultipleProducts(productRequests);
	}
	
	 // GET ALL PRODUCTS - OPEN TO ALL AUTHENTICATED USERS
	@PreAuthorize("hasAnyRole('ADMIN','CUSTOMER')")
	@GetMapping
	public List<ProductResponse> getProducts()
	{
		return productService.getAllProducts();
	}
	
	 // GET SINGLE PRODUCT BY ID
	@PreAuthorize("hasAnyRole('ADMIN','CUSTOMER')")
	@GetMapping("/{id}")
	public ProductResponse getProduct(@PathVariable Long id) {
		return productService.getProductById(id);
	}
	
	 // UPDATE PRODUCT - ADMIN ONLY
	@PreAuthorize("hasRole('ADMIN')")
	 @PutMapping("/{id}")
	public ProductResponse updateProduct(@PathVariable Long id,@Valid @RequestBody ProductRequest request )
	{
		return productService.updateProduct(id, request);
	}
	
	 // DELETE PRODUCT - ADMIN ONLY
	@PreAuthorize("hasRole('Admin')")
	@DeleteMapping("/{id}")
	public String deleteProduct(@PathVariable Long id) {
		productService.deleteProduct(id);
		return "Product Deleted Successfully";
		
	}
	
	@PreAuthorize("hasAnyRole('Admin','CUSTOMER')")
	@GetMapping("/pagination")
	public Page<ProductResponse> getPaginatedProducts(
			 @RequestParam(defaultValue = "0") int page,
		        @RequestParam(defaultValue = "10") int size,
		        @RequestParam(defaultValue = "id") String sortBy,
		        @RequestParam(defaultValue = "asc") String direction
			)
	{
		return productService.getProducts(page,size,sortBy,direction);
	}
	
	
	@PreAuthorize("hasAnyRole('ADMIN','CUSTOMER')")
	@GetMapping("/filter")
	public Page<ProductResponse> filterProduct(
			@RequestParam(required = false) String category,
			@RequestParam(required = false) String brand,
			@RequestParam(required = false) Double minPrice,
		    @RequestParam(required = false) Double maxPrice,
		    @RequestParam(defaultValue = "0") int page,
	        @RequestParam(defaultValue = "10") int size,
	        @RequestParam(defaultValue = "id") String sortBy,
	        @RequestParam(defaultValue = "asc") String direction
			)
	{
		return productService.filterProducts(
	            category,
	            brand,
	            minPrice,
	            maxPrice,
	            page,
	            size,
	            sortBy,
	            direction
	    );
	}
	
	@PreAuthorize("hasAnyRole('ADMIN','CUSTOMER')")
	@GetMapping("/search")
	public List<ProductResponse> searchProducts(@RequestParam String Keyword)
	{
		return productService.searchProducts(Keyword);
	}
	
	@PreAuthorize("hasAnyRole('ADMIN','CUSTOMER')")
	@GetMapping("/brand/{brand}")
	public List<ProductResponse> getProductsByBrand(@PathVariable String brand) {
	    return productService.getProductsByBrand(brand);
	}
	
//	@PreAuthorize("hasRole('ADMIN')")
//	@PostMapping("/{id}/upload-image")
//	public ProductResponse uploadProductImage(
//			 @PathVariable Long id,@RequestParam("image") MultipartFile image)
//	{
//		String imageUrl = imageUploadService.uploadImage(image);
//		return productService.updateProductImage(id, imageUrl);
//	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping("/{productId}/image")
	public ProductImageResponse uploadProductImage(
	        @PathVariable Long productId,
	        @RequestParam("file") MultipartFile file) {

	    return productService.uploadProductImage(productId, file);
	}


	
	@PreAuthorize("hasRole('ADMIN')")
	@DeleteMapping("/{productId}/images/{imageId}")
	public String deleteProductImage(
	        @PathVariable Long productId,
	        @PathVariable Long imageId) {

	    productService.deleteProductImage(productId, imageId);
	    return "Image deleted successfully";
	}
	
//	Multiple Image Upload in a Single Request
	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping(value = "/{productId}/images/bulk", consumes = "multipart/form-data")
	public List<ProductImageResponse> uploadMultipleImages(
	        @PathVariable Long productId,
	        @RequestParam("files") List<MultipartFile> files) {

	    return productService.uploadMultipleImages(productId, files);
	}

	
	@GetMapping("/{productId}/images")
	public List<ProductImageResponse> getProductImages(@PathVariable Long productId) {
	    return productService.getProductImages(productId);
	}

	
	
	
	
//	 @PreAuthorize("hasRole('ADMIN')")
//	 @PostMapping
//	 public String createProduct() {
//	        return "Product created successfully!";
//	    }
//	 
//	  @PreAuthorize("hasAnyRole('ADMIN', 'CUSTOMER')")
//	    @GetMapping
//	    public String getProducts() {
//	        return "Products list";
//	    }
//	  
//
//	    @PreAuthorize("hasRole('ADMIN')")
//	    @DeleteMapping("/{id}")
//	    public String deleteProduct(@PathVariable Long id) {
//	        return "Product deleted";
	    }


