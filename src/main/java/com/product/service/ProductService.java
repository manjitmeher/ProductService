package com.product.service;

import java.util.HashMap;
import java.util.List;
import java.util.Set;

import com.product.dto.ProductDTO;
import com.product.exception.ProductNotFoundException;
import com.product.exception.UserLoginException;

import jakarta.servlet.http.HttpServletRequest;

public interface ProductService {

	public ProductDTO getProductDetails(String productId) throws ProductNotFoundException;
	
	public List<String> getAllCategory();
	
	public List<ProductDTO> getProductByCategory(String category) throws ProductNotFoundException;
	
	public Boolean validateToken(HttpServletRequest request) throws UserLoginException;

	public List<ProductDTO> getAllProducts() throws ProductNotFoundException;

	public List<ProductDTO> productSearch(String desc)  throws ProductNotFoundException;
	
	public List<ProductDTO> getSelectedProducts(Set<String> productSet) throws ProductNotFoundException;

	public Boolean buySelectedProducts(HashMap<String, Long> products);
}
