package com.product.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.product.dto.ProductDTO;
import com.product.dto.UserDTO;
import com.product.entity.Product;
import com.product.exception.ProductNotFoundException;
import com.product.exception.UserLoginException;
import com.product.repository.ProductRepository;

import jakarta.servlet.http.HttpServletRequest;

@Service
public class ProductServiceImpl implements ProductService {

	@Autowired
	private ProductRepository productRepository;
	
	@Autowired
	private RestTemplate restTemplate;
	
	@Override
	public ProductDTO getProductDetails(String productId) throws ProductNotFoundException {
		Optional<Product> optional =  productRepository.findById(productId);
		Product product = optional.orElseThrow(()-> new ProductNotFoundException("Product not found."));
		
		ProductDTO dto = ProductDTO.entityToDto(product);
		return dto;
	}

	@Override
	public List<String> getAllCategory() {
		List<String> categoryList = productRepository.findAllCategory();
		return categoryList;
	}

	@Override
	public List<ProductDTO> getProductByCategory(String category) throws ProductNotFoundException {
		List<Product> productList =  productRepository.findByCategory(category);
		List<ProductDTO> dtoList = new ArrayList<>();
		for(Product product: productList) {
			dtoList.add(ProductDTO.entityToDto(product));
		}
		return dtoList;
	}

	@Override
	public List<ProductDTO> getAllProducts() throws ProductNotFoundException {
		List<Product> productList =  productRepository.findAll();
		List<ProductDTO> dtoList = new ArrayList<>();
		for(Product product: productList) {
			dtoList.add(ProductDTO.entityToDto(product));
		}
		return dtoList;
	}

	@Override
	public List<ProductDTO> productSearch(String text) throws ProductNotFoundException {
		String pattern = "%" + text + "%";
		List<Product> productList =  productRepository.findByNameLikeOrDescriptionLikeOrCategoryLike(pattern, pattern, pattern);
		if(productList.isEmpty()) {
			throw new ProductNotFoundException("No Product found.");
		}
		List<ProductDTO> dtoList = new ArrayList<>();
		for(Product product: productList) {
			dtoList.add(ProductDTO.entityToDto(product));
		}
		return dtoList;
	}

	@Override
	public List<ProductDTO> getSelectedProducts(Set<String> productSet) throws ProductNotFoundException {
		List<Product> productsList = productRepository.findAllById(productSet);
		List<ProductDTO> dtoList = new ArrayList<>();
		for(Product product: productsList) {
			ProductDTO dto = ProductDTO.entityToDto(product);
			dtoList.add(dto);
		}
		return dtoList;
	}
	
	@Override
	public Boolean buySelectedProducts(HashMap<String, Long> products) {
		for(String productId: products.keySet()){
			Optional<Product> optional = productRepository.findById(productId);
			Product product = optional.get();
			product.setQuantity(product.getQuantity() - products.get(productId));
		}
		productRepository.flush();
		return true;
	}

	@Override
	public Boolean validateToken(HttpServletRequest request) throws UserLoginException {
		String authHeader = request.getHeader("Authorization");
		HttpEntity<String> header = this.getHeaderWithAuth(authHeader);
		ResponseEntity<UserDTO> dto = null;
		try{
			String url = "http://localhost:1111/user/getUserByToken";
			dto = restTemplate.exchange(url, HttpMethod.GET, header, UserDTO.class);
		} catch(Exception e) {
			System.out.println("Exception : " + e.getMessage());
			throw new UserLoginException("User has been logged out, Please login again.");
		} finally {
			System.out.println("token validation end");
		}
		return dto.getBody() != null? true: false; 
	}
	
	private HttpEntity<String> getHeaderWithAuth(String authHeader) throws UserLoginException {
		if(authHeader == null || authHeader.equals("") || !authHeader.startsWith("Bearer ")) {
			throw new UserLoginException("User has been logged out, Please login again.");
		}
		HttpHeaders headers = new HttpHeaders();

		headers.set("Authorization", authHeader);
		return new HttpEntity<>(headers);
	}
}
