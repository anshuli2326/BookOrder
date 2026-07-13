package com.bookstore.orderservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bookstore.orderservice.dto.BookDto;
import com.bookstore.orderservice.dto.UserDto;
import com.bookstore.orderservice.entity.Order;
import com.bookstore.orderservice.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController 
{
	@Autowired
	OrderService service;
	
	@GetMapping
	public List<Order> getAllOrders()
	{
		return service.getAllOrders();
	}
	
	@GetMapping("/{id}")
	public Order getOrderById(@PathVariable Long id)
	{
		return service.getOrderById(id);
	}
	
	@PostMapping
	public Order placeOrder(@RequestBody Order order)
	{
		return service.placeOrder(order);
	}
	
	@PostMapping("/{id}")
	public Order updateOrder(@PathVariable Long id, @RequestBody Order order)
	{
		return service.updateOrder(id, order);
	}
	
	@DeleteMapping("/{id}")
	public void cancelOrder(@PathVariable Long id)
	{
		service.cancelOrder(id);
	}
}
