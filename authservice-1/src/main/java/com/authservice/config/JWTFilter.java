package com.authservice.config;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.authservice.service.CustomerUserDetailsService;
import com.authservice.service.JwtService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JWTFilter extends OncePerRequestFilter {
	 @Autowired
	 private JwtService jwtService;
	 
	 @Autowired
    private CustomerUserDetailsService UserDetailsService;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		String authHeader= request.getHeader("Authorization");
//1)		System.out.println(authHeader);
		 if (authHeader != null && authHeader.startsWith("Bearer ")) {
	        String jwt = authHeader.substring(7);
	        System.out.println(jwt);
	         String username = jwtService.validateTokenAndRetrieveSubject(jwt);
	       System.out.println(username);

	        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
	             var userDetails = UserDetailsService.loadUserByUsername(username);
	             var authToken = new UsernamePasswordAuthenticationToken(
	                     userDetails, null, userDetails.getAuthorities());

	             authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
	             SecurityContextHolder.getContext().setAuthentication(authToken);
	         }

		}
		 
		 filterChain.doFilter(request, response);

		
	}
	 
}
