package com.furnicart.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;


@NoArgsConstructor
@AllArgsConstructor

public class ProductRequest {
	
	 @NotBlank(message = "Product name is required")
	  private String name;
	 
	 @NotBlank(message = "Description is required") 
	  private String description;

	 @NotNull(message = "Price is required")
	 @Min(value = 1, message = "Price must be at least 1")
	  private Double price;
	  
	  @NotNull(message = "Stock is required")
	  @Min(value = 0, message = "Stock cannot be negative")
	  private Integer stock;
	  
	  @NotBlank(message = "Category is required")
	  private String category;
	  
	  @NotBlank(message = "Brand is required")
	  private String brand;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public Integer getStock() {
		return stock;
	}

	public void setStock(Integer stock) {
		this.stock = stock;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}
	  
	  

}
