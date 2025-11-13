package com.product.api;

import java.util.HashMap;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.product.dto.ProductDTO;
import com.product.exception.ProductNotFoundException;
import com.product.exception.UserLoginException;
import com.product.service.ProductService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/product")
public class ProductController {

	@Autowired
	private ProductService productService;
	
	@Autowired
	HttpServletRequest request;
	
	@GetMapping("/getProductDetails")
	public ResponseEntity<ProductDTO> getProductDetails(@RequestParam(value = "productId")String productId) throws ProductNotFoundException, UserLoginException{
		productService.validateToken(request);
		ProductDTO dto = productService.getProductDetails(productId);
		return new ResponseEntity<>(dto, HttpStatus.OK);
	}
	
	@GetMapping("/productSearch")
	public ResponseEntity<List<ProductDTO>> productSearch(@RequestParam(value = "desc")String desc) throws ProductNotFoundException, UserLoginException{
		productService.validateToken(request);
		List<ProductDTO> productList = productService.productSearch(desc);
		return new ResponseEntity<>(productList, HttpStatus.OK);
	}
	
	@GetMapping("/getCategories")
	public ResponseEntity<List<String>> getCategories() throws UserLoginException{
		productService.validateToken(request);
		List<String> list = productService.getAllCategory();
		return new ResponseEntity<>(list, HttpStatus.OK);
	}
	
	@GetMapping("/productsByCategory")
	public ResponseEntity<List<ProductDTO>> productsByCategory(@RequestParam(value = "category") String category) throws ProductNotFoundException, UserLoginException{
		productService.validateToken(request);
		List<ProductDTO> list = productService.getProductByCategory(category);
		return new ResponseEntity<>(list, HttpStatus.OK);
	}
	
	@GetMapping("/allProducts")
	public ResponseEntity<List<ProductDTO>> getAllProducts() throws ProductNotFoundException, UserLoginException{
		productService.validateToken(request);
		List<ProductDTO> products = productService.getAllProducts();
		return new ResponseEntity<>(products, HttpStatus.OK);
	}
	
	@PostMapping("/selectedProducts")
	public ResponseEntity<List<ProductDTO>> getSelectedProducts(@RequestBody Set<String> products) throws ProductNotFoundException, UserLoginException{
		productService.validateToken(request);
		List<ProductDTO> productsDTO = productService.getSelectedProducts(products);
		return new ResponseEntity<>(productsDTO, HttpStatus.OK);
	}
	
	@PostMapping("/buySelectedProducts")
	public Boolean buySelectedProducts(@RequestBody HashMap<String, Long> products) throws ProductNotFoundException, UserLoginException{
		productService.validateToken(request);
		Boolean flag = productService.buySelectedProducts(products);
		return flag;
	}
}
