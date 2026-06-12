package com.billiontech.testcart.service;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.billiontech.testcart.dto.CreateOrderRequest;
import com.billiontech.testcart.dto.OrderCreated;
import com.billiontech.testcart.dto.OrderItemDto;
import com.billiontech.testcart.entity.Order;
import com.billiontech.testcart.entity.OrderItem;
import com.billiontech.testcart.entity.Product;
import com.billiontech.testcart.repository.OrderRepository;
import com.billiontech.testcart.repository.ProductRepository;

@Service
public class OrderService 
{
	@Autowired
	private OrderRepository orderRepo;
	
	@Autowired
	private ProductRepository prodRepo;
	
	public OrderCreated createOrder(CreateOrderRequest orderRequest)
	{
		Order order = new Order();
		order.setStatus("PENDING");
		double totalItemsAmount = 0;
		
		for(OrderItemDto item: orderRequest.getOrderItems())
		{
			OrderItem orderItem = new OrderItem();
			orderItem.setName(item.getName());
			orderItem.setPrice(item.getPrice());
			orderItem.setImage(item.getImage());
			orderItem.setQuantity(item.getQuantity());
			
			Product product = prodRepo.findById(item.getProductId())
					.orElseThrow(() -> new RuntimeException("Product Not Found"));
			orderItem.setProduct(product);
			totalItemsAmount += item.getPrice() * item.getQuantity();
			
			order.getOrderItems().add(orderItem);
			
		}
		
		order.setTotalAmount(totalItemsAmount);
		double totalAmount = 0;
		double taxAmount = 10;
		totalAmount = totalItemsAmount + taxAmount;
		order.setTotalAmount(totalAmount);
		order.setTaxAmount(taxAmount);
		order.setTotalItemsAmount(totalItemsAmount);
		String refId = UUID.randomUUID().toString();
		order.setReferenceId(UUID.randomUUID().toString());
		orderRepo.save(order);
		return new OrderCreated(refId);
		
	}
	
	public Order getOrder(String referenceId)
	{
		return orderRepo.findByReferenceId(referenceId).orElseThrow(() -> new RuntimeException("No order found with Ref Id"));
	}
}
