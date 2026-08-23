package com.example.demo.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;

import com.example.demo.models.User;
import com.example.demo.models.UserProjection;

@RepositoryRestResource(excerptProjection = UserProjection.class)   // add this line
public interface UserRepository extends JpaRepository<User, Integer>{
	
	
	
	@RestResource(exported = false)
	public User save(User user); //POST and PUT
	
	public boolean existsByEmail(String email); // checks if the email already exists in user table
	
	public Optional<User> findByEmail(String email);
	
	public boolean existsByMobile(String mobile); // Checking if the mobile already exists in User table

}
