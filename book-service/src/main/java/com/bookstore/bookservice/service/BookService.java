package com.bookstore.bookservice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bookstore.bookservice.entity.Book;
import com.bookstore.bookservice.repository.BookRepository;

@Service
public class BookService 
{
	@Autowired
	BookRepository repository;
	
	public List<Book> getAllBooks()
	{
		return repository.findAll();
	}
	
	public Book getBookbyId(long id)
	{
		return repository.findById(id).orElse(null);
	}
	
	public Book addBook(Book book)
	{
		return repository.save(book);
	}
	
	public void deleteBook(Long id)
	{
		repository.deleteById(id);
	}
	
	public Book updateBook(Long id, Book updatedBook)
	{
		Book existingBook = repository.findById(id).orElse(null);
		
		if(existingBook != null)
		{
			existingBook.setTitle(updatedBook.getTitle());
	        existingBook.setAuthor(updatedBook.getAuthor());
	        existingBook.setIsbn(updatedBook.getIsbn());
	        existingBook.setPrice(updatedBook.getPrice());
	        existingBook.setStock(updatedBook.getStock());
	        existingBook.setCategory(updatedBook.getCategory());
	        
	        return repository.save(existingBook);
		}
		return null;
	}

}
