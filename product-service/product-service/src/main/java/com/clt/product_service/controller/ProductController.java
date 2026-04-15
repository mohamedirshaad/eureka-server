package com.clt.product_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.clt.product_service.entity.Product;
import com.clt.product_service.repository.ProductRepository;

@RestController
@RequestMapping("/products")
public class ProductController {
    
	@Autowired
	private ProductRepository productRepository;
	
	@PostMapping
	public Product addproduct(@RequestBody Product product) {
		return productRepository.save(product);
	}
	
	@GetMapping
	public List<Product> getproduct(){
		return productRepository.findAll();
	}
	
	
	@GetMapping("/{productid}")
	public ResponseEntity<Product> getProductbyid(@PathVariable Long productid){
		Product product=productRepository.findById(productid)
				.orElseThrow(()->new RuntimeException("Product not found with ID:"+productid));
		return ResponseEntity.ok(product);
	}
}
