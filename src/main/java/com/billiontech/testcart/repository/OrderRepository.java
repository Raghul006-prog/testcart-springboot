package com.billiontech.testcart.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.billiontech.testcart.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long>
{
	Optional<Order> findByReferenceId(String referenceId);
}
