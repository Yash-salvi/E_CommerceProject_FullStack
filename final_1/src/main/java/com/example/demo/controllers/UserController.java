package com.example.demo.controllers;

import com.example.demo.repositories.ProductRepository;
import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.JwtTokenUtil;
import com.example.demo.models.LoginDto;
import com.example.demo.models.Token;

//import com.example.demo.models.Product;
import com.example.demo.models.User;
import com.example.demo.models.UserDto;
import com.example.demo.services.UserService;

//import ch.qos.logback.core.subst.Token;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
//@CrossOrigin(origins = "http://localhost:3000")
public class UserController {
	
	private final ProductRepository productRepository;
	@Autowired
	private UserService service;

	UserController(ProductRepository productRepository) {
		this.productRepository = productRepository;
	}
	@Autowired
	private JwtTokenUtil jwtTokenUtil;
	
	@Autowired
	private AuthenticationManager authenticationManager;
	
	@PostMapping("/register")
	public ResponseEntity<?> registerUser(@RequestBody @Valid UserDto dto) {
//		System.out.println("Received dto is valid");
		
		// send dto to service
		User dbUser = service.addUser(dto);
		
		return new ResponseEntity<>(dbUser, HttpStatus.CREATED);
	}
	@PostMapping("/login")
	public ResponseEntity<?> authenticateUser(@RequestBody LoginDto user){
		System.out.println("user controller-login");
		try {
			Authentication authentication = authenticationManager
					.authenticate(new UsernamePasswordAuthenticationToken(
							user.getEmail(), user.getPassword()));
			SecurityContextHolder.getContext().setAuthentication(authentication);
			User authUser = (User) authentication.getPrincipal();
			Token t = new Token();
			t.jwtToken = jwtTokenUtil.generateToken(authUser);
			return new ResponseEntity<>(t,HttpStatus.OK);
		}
		catch(BadCredentialsException e) {
			return new ResponseEntity<>("Error logging in !!",HttpStatus.UNAUTHORIZED);
		}
	}
//	@PostMapping("/products")
//	public List<Product> createProducts(@RequestBody List<Product> products) {
//	    return productRepository.saveAll(products);
//	}
}