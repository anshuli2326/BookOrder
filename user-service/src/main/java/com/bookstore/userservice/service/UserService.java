package com.bookstore.userservice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bookstore.userservice.entity.UserEntity;
import com.bookstore.userservice.repository.UserRepository;

@Service
public class UserService 
{
	@Autowired
	UserRepository repository;
	
	public List<UserEntity> getAllUsers()
	{
		return repository.findAll();
	}
	
	public UserEntity getUserById(Long id)
	{
		return repository.findById(id).orElse(null);
	}
	
	public UserEntity registerUser(UserEntity user)
	{
		return repository.save(user);
	}
	
	public void deleteUser(Long id)
	{
		repository.deleteById(id);
	}
	
	public UserEntity updateUser(Long id, UserEntity user)
	{
		UserEntity existingUser = repository.findById(id).orElse(null);
		
		if(existingUser!=null)
		{
			existingUser.setName(user.getName());
			existingUser.setAddress(user.getAddress());
			existingUser.setEmail(user.getEmail());
			existingUser.setPassword(user.getPassword());
			existingUser.setPhone(user.getPhone());
			
			return repository.save(existingUser);
		}
		return null;
	}
}
