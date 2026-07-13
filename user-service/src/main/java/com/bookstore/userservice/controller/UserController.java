package com.bookstore.userservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bookstore.userservice.entity.UserEntity;
import com.bookstore.userservice.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController 
{
	@Autowired
	UserService service;
	
	@GetMapping
	public List<UserEntity> getAllUser()
	{
		return service.getAllUsers();		
	}
	
	@GetMapping("/{id}")
	public UserEntity getUserById(@PathVariable Long id)
	{
		return service.getUserById(id);
	}
	
	@PostMapping
	public UserEntity registerUser(@RequestBody UserEntity user)
	{
		return service.registerUser(user);
	}
	
	@DeleteMapping("/{id}")
	public void deleteUser(@PathVariable Long id)
	{
		service.deleteUser(id);
	}
	
	@PostMapping("/{id}")
	public UserEntity updateUser(@PathVariable Long id, @RequestBody UserEntity user)
	{
		return service.updateUser(id,user);
	}

}
