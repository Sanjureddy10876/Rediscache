package com.example.redis.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.example.redis.entity.SearchEntity;
import com.example.redis.repository.ProductRepository;
import com.example.redis.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService{
	
	@Autowired
	private ProductRepository productRepository;

	@Override 
	@Cacheable(value = "products", key = "#id")
	public SearchEntity SearchProductId(Long id) {
		
		System.out.println("Fetching from DB");
		return productRepository.findById(id).orElseThrow(()->  new RuntimeException("Product Not found"));
	}

	
	
	

}
