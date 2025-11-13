package com.product.dto;

import com.product.entity.Product;

public class ProductDTO {

	private String productId;
	private String name;
	private String description;
	private String category;
	private Double price;
	private Double discount;
	private Long quantity;
	
	public String getProductId() {
		return productId;
	}
	public void setProductId(String productId) {
		this.productId = productId;
	}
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
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public Double getPrice() {
		return price;
	}
	public void setPrice(Double price) {
		this.price = price;
	}
	public Double getDiscount() {
		return discount;
	}
	public void setDiscount(Double discount) {
		this.discount = discount;
	}
	public Long getQuantity() {
		return quantity;
	}
	public void setQuantity(Long quantity) {
		this.quantity = quantity;
	}
	
	public static Product dtoToEntity(ProductDTO dto) {
		Product product = new Product();
		product.setProductId(dto.getProductId());
		product.setName(dto.getName());
		product.setDescription(dto.getDescription());
		product.setPrice(dto.getPrice());
		product.setDiscount(dto.getDiscount());
		product.setCategory(dto.getCategory());
		product.setQuantity(dto.getQuantity());
				
		return product;
	}
	
	public static ProductDTO entityToDto(Product product) {
		ProductDTO dto = new ProductDTO();
		dto.setProductId(product.getProductId());
		dto.setName(product.getName());
		dto.setDescription(product.getDescription());
		dto.setPrice(product.getPrice());
		dto.setDiscount(product.getDiscount());
		dto.setCategory(product.getCategory());
		dto.setQuantity(product.getQuantity());
				
		return dto;
	}
}
