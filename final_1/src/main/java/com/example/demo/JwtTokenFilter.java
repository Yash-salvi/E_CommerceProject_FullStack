package com.example.demo;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import com.example.demo.services.MyUserDetailsService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtTokenFilter extends OncePerRequestFilter {

	@Autowired
	private JwtTokenUtil jwtTokenUtil;
	@Autowired
	private MyUserDetailsService myUserDetailsService;
	
	@Override
	protected void doFilterInternal(
			HttpServletRequest request, 
			HttpServletResponse response, 
			FilterChain filterChain)
			throws ServletException, IOException {
		
		 String header = request.getHeader(HttpHeaders.AUTHORIZATION);
		 
		 if (! StringUtils.hasText(header) || ! header.startsWith("Bearer ")) {
			 filterChain.doFilter(request, response);
			 return ;
		 }
		 // on login , as header and bearer token is missing, request will be returned from here itself
		 
		 String token = header.substring(7).trim();
		 
		 if (!StringUtils.hasText(token) || !jwtTokenUtil.validate(token)) {
			 filterChain.doFilter(request, response);
			 return;
		 }
		 
		 try {
			 UserDetails userDetails = myUserDetailsService.loadUserByUsername(jwtTokenUtil.getUsername(token));
			 
			 UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(userDetails, userDetails.getPassword(), userDetails.getAuthorities());
			 
			 authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
			 SecurityContextHolder.getContext().setAuthentication(authentication);
		 } catch (Exception e) {
			 SecurityContextHolder.clearContext();
		 }
		 filterChain.doFilter(request, response);
	}
}