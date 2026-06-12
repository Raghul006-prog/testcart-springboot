package com.billiontech.testcart.seed;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;
import com.billiontech.testcart.entity.Product;
import com.billiontech.testcart.repository.ProductRepository;

@Component
public class ProductSeed implements CommandLineRunner 
{
	
	private final ProductRepository productRepository;
	
	public ProductSeed(@Lazy ProductRepository productRepository) 
	{
        this.productRepository = productRepository;
	}
	
	@Override
	public void run(String... args) throws Exception
	{
		if(productRepository.count() == 0)
		{
			List<Product> demoProducts = List.of(new Product(null, "Apple iPhone", 799.0, "Smartphone with a16 Chip", "iPhone", 4.8,"Amazon", 5, 0, List.of("/product/1.webp")),
					new Product(null, "Samsung Galaxy S24", 749.0, "Flagship Android phone with AI features", "Android", 4.7, "Samsung", 10, 5, List.of("/product/2.webp")),
					new Product(null, "OnePlus 12", 699.0, "Fast performance smartphone with Snapdragon 8 Gen 3", "Android", 4.6, "OnePlus", 8, 7, List.of("/product/3.webp")),
					new Product(null, "Sony WH-1000XM5", 349.0, "Noise cancelling wireless headphones", "Laptop", 4.9, "Sony", 15, 10, List.of("/product/4.webp")),
					new Product(null, "Dell XPS 13", 1199.0, "Ultra-portable premium laptop", "Laptop", 4.5, "Dell", 6, 8, List.of("/product/5.jpg")),
					new Product(null, "Apple iPad Air", 599.0, "Lightweight tablet with M2 chip", "iPhone", 4.8, "Apple", 12, 6,  List.of("/product/6.jpg"))
					);
			
			productRepository.saveAll(demoProducts);
			System.out.println("Seeded Demo Products!");
		}
		else
		{
			System.out.println("Products Already Exists! Skipping Seeds");
		}
	}
}
