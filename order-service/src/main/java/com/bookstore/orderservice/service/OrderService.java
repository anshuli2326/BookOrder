package com.bookstore.orderservice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.bookstore.orderservice.dto.BookDto;
import com.bookstore.orderservice.dto.UserDto;
import com.bookstore.orderservice.entity.Order;
import com.bookstore.orderservice.exception.BookNotFoundException;
import com.bookstore.orderservice.exception.OutOfStockException;
import com.bookstore.orderservice.exception.UserNotFoundException;
import com.bookstore.orderservice.repository.OrderRepository;

@Service
public class OrderService 
{
	@Autowired
	OrderRepository repository;
	
	@Autowired
	private RestTemplate restTemplate;
	
	public List<Order> getAllOrders()
	{
		return repository.findAll();
	}
	
	public Order getOrderById(Long id)
	{
		return repository.findById(id).orElse(null);
	}
	
	public Order placeOrder(Order order)
	{
		UserDto user = checkUser(order.getUserId());
		if(user==null)
		{
			throw new UserNotFoundException("User not found");
		}
		
		BookDto book = checkBook(order.getBookId());
		
		if(book ==null)
		{
			throw new BookNotFoundException("Book not found");
		}
		
		if(book.getStock()< order.getQuantity())
		{
			throw new OutOfStockException("Book is out of stock");
		}
		order.setTotalPrice(book.getPrice()*order.getQuantity());
		order.setStatus("Placed");
		
		book.setStock(book.getStock()-order.getQuantity());
		updateBook(book);
		
		return repository.save(order);
	}
	
	public Order updateOrder(Long id, Order order)
	{
		Order existingOrder = repository.findById(id).orElse(null);
		
		if(existingOrder != null)
		{
			existingOrder.setBookId(order.getBookId());
			existingOrder.setUserId(order.getUserId());
			existingOrder.setStatus(order.getStatus());
			existingOrder.setStatus(order.getStatus());
			existingOrder.setTotalPrice(order.getTotalPrice());
			
			return repository.save(existingOrder);
		}
		return null;
	}
	
	public void cancelOrder(Long id)
	{
		repository.deleteById(id);
	}
	
	public UserDto checkUser(Long userId) 
	{
	    UserDto user = restTemplate.getForObject(
	            "http://localhost:8081/users/"+userId,
	            UserDto.class);
	    
	    return user;   
	}
	
	public BookDto checkBook(Long bookId)
	{
		BookDto book = restTemplate.getForObject(
				"http://localhost:8080/books/" + bookId,
				BookDto.class);
		
		return book;
	}
	public void updateBook(BookDto book) {

        restTemplate.put(
                "http://localhost:8080/books/" + book.getId(),
                book);
    }
	
	

}
