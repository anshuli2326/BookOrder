package com.bookstore.bookservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bookstore.bookservice.entity.Book;
import com.bookstore.bookservice.service.BookService;

@RestController
@RequestMapping("/books")
public class BookController 
{
	@Autowired
	BookService service;
	
	@GetMapping
	public List<Book> getAllBooks()
	{
		return service.getAllBooks();
	}
	
	@GetMapping("/{id}")
	public Book getBookById(@PathVariable Long id)
	{
		return service.getBookbyId(id);
	}
	
	@PostMapping
	public Book addBook(@RequestBody Book book)
	{
		return service.addBook(book);
	}
	
	@DeleteMapping("/{id}")
	public void deleteBook(@PathVariable Long id)
	{
		service.deleteBook(id);
	}
	
	@PutMapping("/{id}")
	public Book updateBook(@PathVariable Long id, @RequestBody Book book)
	{
		return service.updateBook(id, book);
	
	}
	

}
