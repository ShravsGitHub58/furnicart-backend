package com.furnicart.service.impl;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.furnicart.dto.ProductImageResponse;
import com.furnicart.dto.ProductRequest;
import com.furnicart.dto.ProductResponse;
import com.furnicart.entity.Product;
import com.furnicart.entity.ProductImage;
import com.furnicart.exception.ProductNotFoundException;
import com.furnicart.exception.ResourceNotFoundException;
import com.furnicart.repository.ProductImageRepository;
import com.furnicart.repository.ProductRepository;
import com.furnicart.service.ProductService;
import com.furnicart.spec.ProductSpecification;


@Service
public class ProductServiceImpl implements ProductService{
	
	 @Autowired
	 private ProductRepository productRepository;
	 @Autowired
	 private ImageUploadService imageUploadService;
	 @Autowired
	 private ProductImageRepository productImageRepository;

	 @Autowired
	 private Cloudinary cloudinary;
	@Override
	public ProductResponse createProduct(ProductRequest request) {
		
		Product product = new Product();
		 product.setName(request.getName());
		 product.setBrand(request.getBrand());
		 product.setCategory(request.getCategory());
		 product.setDescription(request.getDescription());
		 product.setPrice(request.getPrice());
		 product.setStock(request.getStock());
		 
		 Product saved = productRepository.save(product);
		 
		return convertToResponse(saved);
	}

	@Override
	public ProductResponse updateProduct(Long id, ProductRequest request) {
		
		Product product = productRepository.findById(id)
				.orElseThrow(() -> new ProductNotFoundException("Product not found with id: " + id));
				
					product.setName(request.getName());
					product.setDescription(request.getDescription());
					product.setPrice(request.getPrice());
					 product.setStock(request.getStock());
					 product.setBrand(request.getBrand());
					 product.setCategory(request.getCategory());
					 
					 Product updated = productRepository.save(product);
				
		return convertToResponse(updated);
	}

	@Override
	public void deleteProduct(Long id) {
		if(!productRepository.existsById(id)) {
			
			throw new ProductNotFoundException("Product not found with id: " + id);
		}
		productRepository.deleteById(id);
	}

	@Override
	public ProductResponse getProductById(Long id) {
		Product product = productRepository.findById(id).orElseThrow(() -> new ProductNotFoundException("Product not found with id: " + id));
		
		
		return convertToResponse(product);
	}

	@Override
	public List<ProductResponse> getAllProducts() {
		
		return productRepository.findAll()
				.stream()
				.map(this::convertToResponse)
				.collect(Collectors.toList());
	}
	
	private ProductResponse convertToResponse(Product product) {
	    return new ProductResponse(
	            product.getId(),
	            product.getName(),
	            product.getPrice(),
	            product.getStock(),
	            product.getCategory(),
	            product.getImageUrl() // ✅ return URL
	    );
	}

	@Override
	public Page<ProductResponse> getProducts(int page, int size, String sortBy, String direction) {
		Sort sort = direction.equalsIgnoreCase("desc")
				? Sort.by(sortBy).descending()
				: Sort.by(sortBy).ascending();
		
		PageRequest pageRequest = PageRequest.of(page,size,sort);
		
		Page<Product> productPage = productRepository.findAll(pageRequest);
		return productPage.map(this::convertToResponse);
	}

	@Override
	public Page<ProductResponse> filterProducts(String category, String brand, Double minPrice, Double maxPrice,
			int page, int size, String sortBy, String direction) {

		  Sort sort =direction.equalsIgnoreCase("desc")
				  ? Sort.by(sortBy).descending()
				  :Sort.by(sortBy).ascending();
		 

		   
		    
		    PageRequest pageRequest = PageRequest.of(page, size,sort);
		 
		    
		    Specification<Product> spec = Specification.where(
		            ProductSpecification.hasCategory(category)
		    ).and(ProductSpecification.hasBrand(brand))
		     .and(ProductSpecification.minPrice(minPrice))
		     .and(ProductSpecification.maxPrice(maxPrice));

		  
		
		    Page<Product> productPage = productRepository.findAll(spec, pageRequest);

		    return productPage.map(this::convertToResponse);
	}

	@Override
	public List<ProductResponse> searchProducts(String keyword) {
		List<Product> products	= productRepository.searchProducts(keyword);	
		return products.stream().map(this::convertToResponse).toList();
	}

	@Override
	public List<String> getAllBrands() {
		return productRepository.findAllBrands();		
	}

	@Override
	public List<ProductResponse> getProductsByBrand(String brand) {
		List<Product> products = productRepository.findByBrandIgnoreCase(brand);
		return products.stream().map(this::convertToResponse).toList();
	}
//
//	@Override
//	public ProductResponse updateProductImage(Long id, String imageUrl) {
//		Product product = productRepository.findById(id)
//	            .orElseThrow(() -> new RuntimeException("Product not found"));
//
//	    product.setImageUrl(imageUrl);
//
//	    Product updated = productRepository.save(product);
//	    return convertToResponse(updated);
//	}
	@Override
	public ProductImageResponse uploadProductImage(Long productId, MultipartFile file) {

	    Product product = productRepository.findById(productId)
	            .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

	    try {
	        String imageUrl = imageUploadService.uploadImage(file);

	        ProductImage productImage = new ProductImage();
	        productImage.setImageUrl(imageUrl);
	        productImage.setProduct(product);

	        productImageRepository.save(productImage);

	        return new ProductImageResponse(
	                productImage.getId(),
	                imageUrl,
	                productImage.getPublicId(),
	                productId
	        );

	    } catch (Exception e) {
	        throw new RuntimeException("Image upload failed: " + e.getMessage());
	    }
	}

	
	@Override
	public List<ProductResponse> createMultipleProducts(List<ProductRequest> productRequests) {

	    List<Product> products = productRequests.stream()
	            .map(req -> {
	                Product product = new Product();
	                product.setName(req.getName());
	                product.setPrice(req.getPrice());
	                product.setStock(req.getStock());
	                product.setCategory(req.getCategory());
	                product.setBrand(req.getBrand());
	                return product;
	            })
	            .toList();

	    List<Product> savedProducts = productRepository.saveAll(products);

	    return savedProducts.stream()
	            .map(this::convertToResponse)
	            .toList();
	}
	 // getters and setters
	@Override
	public void deleteProductImage(Long productId, Long imageId) {
		 Product product	 = productRepository.findById(productId)
				 .orElseThrow(() ->new ResourceNotFoundException("Product not found"));
		 ProductImage image = productImageRepository.findById(imageId)
		            .orElseThrow(() -> new ResourceNotFoundException("Image not found"));
		 if (!image.getProduct().getId().equals(productId)) {
		        throw new IllegalStateException("Image does not belong to this product");
		    }
		 productImageRepository.delete(image);
		 
	}
	@Override
	public List<ProductImageResponse> uploadMultipleImages(Long productId, List<MultipartFile> files) {

	    Product product = productRepository.findById(productId)
	            .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

	    List<ProductImageResponse> responses = new ArrayList<>();

	    for (MultipartFile file : files) {
	        try {
	            Map uploadResult = cloudinary.uploader().upload(
	                    file.getBytes(),
	                    ObjectUtils.emptyMap()
	            );

	            String imageUrl = uploadResult.get("secure_url").toString();
	            String publicId = uploadResult.get("public_id").toString();

	            ProductImage image = new ProductImage();
	            image.setImageUrl(imageUrl);
	            image.setPublicId(publicId);
	            image.setProduct(product);

	            productImageRepository.save(image);

	            responses.add(new ProductImageResponse(
	                    image.getId(),
	                    imageUrl,
	                    publicId,
	                    productId
	            ));

	        } catch (IOException e) {
	            throw new RuntimeException("Failed to read file bytes: " + e.getMessage());
	        } catch (Exception e) {
	            throw new RuntimeException("Cloudinary upload failed: " + e.getMessage());
	        }
	    }


	    return responses;
	}


	@Override
	public List<ProductImageResponse> getProductImages(Long productId) {

	    productRepository.findById(productId)
	            .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

	    return productImageRepository.findByProductId(productId)
	            .stream()
	            .map(img -> new ProductImageResponse(
	                    img.getId(),
	                    img.getImageUrl(),
	                    img.getPublicId(),
	                    productId
	            ))
	            .toList();
	}

//	@Override
//	public ProductResponse updateProductImage(Long id, String imageUrl) {
//		// TODO Auto-generated method stub
//		return null;
//	}

	




}
