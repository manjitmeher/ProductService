package com.product.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.product.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, String> {

	@Query("SELECT DISTINCT category FROM Product")
    List<String> findAllCategory();

	List<Product> findByCategory(String category);
	
    List<Product> findByNameLikeOrDescriptionLikeOrCategoryLike(String pattern1, String pattern2, String pattern3);

}
