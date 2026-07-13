package com.bookstore.userservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookstore.userservice.entity.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity, Long>
{

}
