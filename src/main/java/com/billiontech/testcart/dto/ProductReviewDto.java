package com.billiontech.testcart.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ProductReviewDto 
{
	public Long getProductId() {
		return productId;
	}
	public void setProductId(Long productId) {
		this.productId = productId;
	}
	public String getComment() {
		return comment;
	}
	public void setComment(String comment) {
		this.comment = comment;
	}
	public Double getRating() {
		return rating;
	}
	public void setRating(Double rating) {
		this.rating = rating;
	}
	
	@NotNull(message = "Product ID is required")
	private Long productId;
	
	@NotBlank(message = "Comment cannot be blank")
	private String comment;
	
	@NotNull(message = "Rating is required")
    @Min(value = 1, message = "Rating must be at least 1")
	private Double rating;
	
	
}
