package com.billiontech.testcart.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.billiontech.testcart.entity.ProductReview;

public interface ProductReviewRepository extends JpaRepository<ProductReview, Long>
{
	
}
