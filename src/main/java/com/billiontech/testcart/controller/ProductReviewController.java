package com.billiontech.testcart.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.billiontech.testcart.dto.ProductReviewDto;
import com.billiontech.testcart.service.ProductService;

import jakarta.validation.Valid;


@RestController
@RequestMapping("api/products/reviews")
public class ProductReviewController 
{
	@Autowired
	private ProductService productService;
	
	@PostMapping
	public ResponseEntity<?> addReview(@Valid @RequestBody ProductReviewDto reviewDto)
	{
		productService.addReview(reviewDto);
		return ResponseEntity.status(HttpStatus.CREATED).body("Review Added");
		
	}
}
