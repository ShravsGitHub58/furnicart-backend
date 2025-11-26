package com.furnicart.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;

import com.furnicart.dto.ProductImageResponse;
import com.furnicart.dto.ProductRequest;
import com.furnicart.dto.ProductResponse;

public interface ProductService {

    ProductResponse createProduct(ProductRequest request);

    ProductResponse updateProduct(Long id, ProductRequest request);

    void deleteProduct(Long id);

    ProductResponse getProductById(Long id);

    List<ProductResponse> getAllProducts();
    
    Page<ProductResponse> getProducts(int page, int size, String sortBy, String direction);
    
    Page<ProductResponse> filterProducts(
            String category,
            String brand,
            Double minPrice,
            Double maxPrice,
            int page,
            int size,
            String sortBy,
            String direction
    );
    
    List<ProductResponse> searchProducts(String keyword);
    
    List<String> getAllBrands();
    List<ProductResponse> getProductsByBrand(String brand);

//    ProductResponse updateProductImage(Long id, String imageUrl);
    
    List<ProductResponse> createMultipleProducts(List<ProductRequest> productRequests);
    public ProductImageResponse uploadProductImage(Long productId, MultipartFile file);

    void deleteProductImage(Long productId, Long imageId);
    List<ProductImageResponse> uploadMultipleImages(Long productId, List<MultipartFile> files);
    List<ProductImageResponse> getProductImages(Long productId);


}
