package com.authservice.service;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.authservice.dto.APIResponse;
import com.authservice.dto.UserDto;
import com.authservice.entities.User;
import com.authservice.repository.UserRepository;

@Service
public class AuthService {
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;


	public APIResponse<String> register(UserDto userDto) {
		
		//check whether username exists 
	       if(userRepository.existsByUsername(userDto.getUsername()))
	       {
			APIResponse<String> response = new APIResponse<>();
			response.setMessage("Registration Failed");
			response.setStatusCode(500);
			response.setData("User with username already exists");
			return response;
		    }
	    
	       //check whether email exists
	       if(userRepository.existsByEmail(userDto.getEmail()))
	       {
			APIResponse<String> response = new APIResponse<>();
			response.setMessage("Registration Failed");
			response.setStatusCode(500);
			response.setData("User with Email Id exists");
			return response;
	        }
	     
	       //Encode the password before saving that to the database
	       String encryptedPassword = passwordEncoder.encode(userDto.getPassword());
	     
	       //now take this userDto content & copy that to user entity
	       //Q)how to copy? A) Spring provides a class called as BeanUtills
	       
	         User user = new User();
	 		BeanUtils.copyProperties(userDto, user);
	 		user.setPassword(encryptedPassword);
	 		user.setRole("ROLE_USER");
	 		
	 	//finally save the user and return response as APIResponse(which means ever method that am gone develope now, will return APIRespons only now .we are structuring the way the response will go now).
	        User savedUser = userRepository.save(user);
	        
	        APIResponse<String> response = new APIResponse<>();
	        response.setMessage("Registration Completed");
			response.setStatusCode(201);
			response.setData("User has been registred");
			
			return response;

	 		

	}

}
