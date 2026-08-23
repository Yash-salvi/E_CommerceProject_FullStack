package com.example.demo.models;

import java.util.List;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

// DTO - Data Transfer Object

// data validation
public class UserDto {
	@NotNull(message = "username is required")
	private String username;
	
	@Email(message = "please enter valid email id")
	@NotNull(message = "email is required")
	private String email;
	
	@NotNull(message= "password is required")
	@Pattern(regexp = "[a-zA-Z0-9@#_]*",message="Password can contain alphabets, digits, @#_ only")
	@Size(min=6,max=12,message= "password must contain at least 6 character length")
	private String password;
	
	@NotNull(message= "Mobile is required")
	@Size(min=10,max=10,message= "mobile must contain  10 digits")
	private String mobile;
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getMobile() {
		return mobile;
	}
	public void setMobile(String mobile) {
		this.mobile = mobile;
	}
	public List<String> getRoles() {
		return roles;
	}
	public void setRoles(List<String> roles) {
		this.roles = roles;
	}
	private List<String> roles;
}
